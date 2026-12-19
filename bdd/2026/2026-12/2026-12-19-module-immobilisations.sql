BEGIN;

CREATE FUNCTION getseqimmobilisation() RETURNS bigint LANGUAGE plpgsql AS $$ BEGIN RETURN nextval('seq_immobilisation'); END; $$;
CREATE FUNCTION getseqimmoamortissement() RETURNS bigint LANGUAGE plpgsql AS $$ BEGIN RETURN nextval('seq_immo_amortissement'); END; $$;
CREATE FUNCTION getseqimmohistorique() RETURNS bigint LANGUAGE plpgsql AS $$ BEGIN RETURN nextval('seq_immohistorique'); END; $$;
CREATE FUNCTION getseqimmogroupe() RETURNS bigint LANGUAGE plpgsql AS $$ BEGIN RETURN nextval('seq_immo_groupe'); END; $$;
CREATE FUNCTION getseqimmobilisationfille() RETURNS bigint LANGUAGE plpgsql AS $$ BEGIN RETURN nextval('seq_immobilisationfille'); END; $$;

CREATE TABLE immobilisation (
    id varchar(50) NOT NULL,
    code varchar(50) NOT NULL,
    designation varchar(255) NOT NULL,
    categorie varchar(50),
    description varchar(500),
    dateacquisition date NOT NULL,
    datemiseenservice date NOT NULL,
    valeuracquisition numeric(20,2) NOT NULL,
    valeurresiduelle numeric(20,2) DEFAULT 0 NOT NULL,
    duree numeric(5,0) NOT NULL,
    datesaisie date,
    iduser varchar(50),
    etat numeric DEFAULT 1 NOT NULL,
    CONSTRAINT immobilisation_pkey PRIMARY KEY (id),
    CONSTRAINT immobilisation_code_key UNIQUE (code),
    CONSTRAINT immobilisation_categorie_fkey FOREIGN KEY (categorie) REFERENCES compta_compte(id),
    CONSTRAINT immobilisation_duree_check CHECK (duree BETWEEN 1 AND 100),
    CONSTRAINT immobilisation_valeur_check CHECK (valeuracquisition > 0 AND valeurresiduelle >= 0 AND valeurresiduelle <= valeuracquisition),
    CONSTRAINT immobilisation_date_check CHECK (datemiseenservice >= dateacquisition)
);

CREATE TABLE amortissement (
    id varchar(50) NOT NULL,
    idimmobilisation varchar(50) NOT NULL,
    exercice numeric(4,0) NOT NULL,
    datedebut date NOT NULL,
    datefin date NOT NULL,
    jours numeric(5,0) NOT NULL,
    valeurorigine numeric(20,2) NOT NULL,
    valeurresiduelle numeric(20,2) NOT NULL,
    duree numeric(5,0) NOT NULL,
    taux numeric(10,4) NOT NULL,
    baseamortissable numeric(20,2) NOT NULL,
    dotation numeric(20,2) NOT NULL,
    cumul numeric(20,2) NOT NULL,
    vnc numeric(20,2) NOT NULL,
    datesaisie date,
    datevalidation date,
    iduser varchar(50),
    etat numeric DEFAULT 1 NOT NULL,
    CONSTRAINT amortissement_pkey PRIMARY KEY (id),
    CONSTRAINT amortissement_immobilisation_fkey FOREIGN KEY (idimmobilisation) REFERENCES immobilisation(id),
    CONSTRAINT amortissement_montant_check CHECK (dotation >= 0 AND cumul <= baseamortissable AND vnc >= 0),
    CONSTRAINT amortissement_periode_check CHECK (datefin >= datedebut AND jours > 0)
);

CREATE UNIQUE INDEX amortissement_exercice_unique ON amortissement (idimmobilisation, exercice) WHERE etat > 0;
CREATE INDEX amortissement_exercice_idx ON amortissement (exercice);

CREATE TABLE immobilisationhistorique (
    id varchar(50) NOT NULL,
    idimmobilisation varchar(50) NOT NULL,
    daty date NOT NULL,
    heure varchar(50),
    iduser varchar(50),
    motif varchar(500),
    details varchar(3000),
    ancienvaleuracquisition numeric(20,2),
    nouveauvaleuracquisition numeric(20,2),
    ancienvaleurresiduelle numeric(20,2),
    nouveauvaleurresiduelle numeric(20,2),
    ancienduree numeric(5,0),
    nouveauduree numeric(5,0),
    anciendatemiseenservice date,
    nouveaudatemiseenservice date,
    CONSTRAINT immobilisationhistorique_pkey PRIMARY KEY (id)
);

CREATE INDEX immobilisationhistorique_immobilisation_idx ON immobilisationhistorique (idimmobilisation);

CREATE TABLE immobilisationcomposee (
    id varchar(50) NOT NULL,
    designation varchar(255) NOT NULL,
    description varchar(500),
    datesaisie date,
    iduser varchar(50),
    etat numeric DEFAULT 1 NOT NULL,
    CONSTRAINT immobilisationcomposee_pkey PRIMARY KEY (id)
);

CREATE TABLE immobilisationcomposeefille (
    id varchar(50) NOT NULL,
    idimmobilisationcomposee varchar(50) NOT NULL,
    idimmobilisation varchar(50) NOT NULL,
    CONSTRAINT immobilisationcomposeefille_pkey PRIMARY KEY (id),
    CONSTRAINT immobilisationcomposeefille_immobilisation_key UNIQUE (idimmobilisation),
    CONSTRAINT immobilisationcomposeefille_composee_fkey FOREIGN KEY (idimmobilisationcomposee) REFERENCES immobilisationcomposee(id),
    CONSTRAINT immobilisationcomposeefille_immobilisation_fkey FOREIGN KEY (idimmobilisation) REFERENCES immobilisation(id)
);

CREATE INDEX immobilisationcomposeefille_composee_idx ON immobilisationcomposeefille (idimmobilisationcomposee);

CREATE VIEW immobilisationcategorie AS
SELECT id, (compte || ' - ' || trim(libelle))::varchar(255) AS val, trim(libelle)::varchar(255) AS desce
FROM compta_compte
WHERE compte ~ '^(20|21[2-8])';

CREATE VIEW immobilisation_saisie AS
SELECT id, code, designation, categorie, description, dateacquisition, datemiseenservice,
       valeuracquisition, valeurresiduelle, duree, ''::varchar(500) AS motif
FROM immobilisation;

CREATE VIEW immobilisation_lib AS
SELECT i.id, i.code, i.designation, i.categorie, cat.val AS categorielib, i.description,
       i.dateacquisition, i.datemiseenservice, i.valeuracquisition, i.valeurresiduelle, i.duree,
       (i.valeuracquisition - i.valeurresiduelle)::numeric(20,2) AS valeuramortissable,
       round((i.valeuracquisition - i.valeurresiduelle) / i.duree, 2)::numeric(20,2) AS dotationannuelle,
       round(100 / i.duree, 2)::numeric(10,2) AS taux,
       coalesce(a.cumul, 0)::numeric(20,2) AS cumulvalide,
       (i.valeuracquisition - coalesce(a.cumul, 0))::numeric(20,2) AS vnc,
       a.dernierexercice::varchar(10) AS dernierexercice,
       g.id AS idimmobilisationcomposee, g.designation AS composeelib,
       i.datesaisie, i.iduser, i.etat
FROM immobilisation i
LEFT JOIN immobilisationcategorie cat ON cat.id = i.categorie
LEFT JOIN (SELECT idimmobilisation, sum(dotation) AS cumul, max(exercice) AS dernierexercice
           FROM amortissement WHERE etat >= 11 GROUP BY idimmobilisation) a ON a.idimmobilisation = i.id
LEFT JOIN immobilisationcomposeefille f ON f.idimmobilisation = i.id
LEFT JOIN immobilisationcomposee g ON g.id = f.idimmobilisationcomposee;

CREATE VIEW amortissement_lib AS
SELECT a.id, a.idimmobilisation, i.code, i.designation, a.exercice::varchar(4) AS annee, a.exercice,
       a.datedebut, a.datefin, a.jours, a.valeurorigine, a.valeurresiduelle, a.duree, a.taux,
       a.baseamortissable, a.dotation, a.cumul, a.vnc, a.datesaisie, a.datevalidation, a.iduser, a.etat,
       CASE WHEN a.etat >= 11 THEN 'VALIDE' WHEN a.etat = 0 THEN 'REMPLACE' ELSE 'PREVISIONNEL' END::varchar(50) AS etatlib,
       f.idimmobilisationcomposee
FROM amortissement a
JOIN immobilisation i ON i.id = a.idimmobilisation
LEFT JOIN immobilisationcomposeefille f ON f.idimmobilisation = a.idimmobilisation;

CREATE VIEW immobilisationhistorique_lib AS
SELECT h.*, coalesce(u.nomuser, h.iduser)::varchar(250) AS utilisateurlib
FROM immobilisationhistorique h
LEFT JOIN utilisateur u ON u.refuser::varchar = h.iduser;

CREATE VIEW immobilisationcomposeefille_lib AS
SELECT f.id, f.idimmobilisationcomposee, f.idimmobilisation, i.code, i.designation, i.datemiseenservice, i.duree,
       i.valeuracquisition, i.valeurresiduelle, i.valeuramortissable, i.dotationannuelle, i.cumulvalide, i.vnc
FROM immobilisationcomposeefille f
JOIN immobilisation_lib i ON i.id = f.idimmobilisation;

CREATE VIEW immobilisationcomposee_lib AS
SELECT g.id, g.designation, g.description, g.datesaisie, g.iduser, g.etat,
       count(f.id) AS nombre,
       coalesce(max(f.duree), 0)::numeric(5,0) AS dureemax,
       coalesce(sum(f.valeuracquisition), 0)::numeric(20,2) AS valeuracquisition,
       coalesce(sum(f.valeuramortissable), 0)::numeric(20,2) AS valeuramortissable,
       coalesce(sum(f.cumulvalide), 0)::numeric(20,2) AS cumulvalide,
       coalesce(sum(f.vnc), 0)::numeric(20,2) AS vnc
FROM immobilisationcomposee g
LEFT JOIN immobilisationcomposeefille_lib f ON f.idimmobilisationcomposee = g.id
GROUP BY g.id, g.designation, g.description, g.datesaisie, g.iduser, g.etat;

CREATE VIEW amortissementcompose AS
SELECT (t.idimmobilisationcomposee || '-' || t.exercice)::varchar(60) AS id,
       t.idimmobilisationcomposee, t.exercice::varchar(4) AS annee,
       g.valeuracquisition AS valeurorigine, g.valeuramortissable AS baseamortissable,
       t.dotation::numeric(20,2) AS dotation,
       t.dotationvalidee::numeric(20,2) AS dotationvalidee,
       (sum(t.dotation) OVER w)::numeric(20,2) AS cumul,
       (g.valeuracquisition - sum(t.dotation) OVER w)::numeric(20,2) AS vnc
FROM (SELECT f.idimmobilisationcomposee, a.exercice, sum(a.dotation) AS dotation,
             sum(CASE WHEN a.etat >= 11 THEN a.dotation ELSE 0 END) AS dotationvalidee
      FROM immobilisationcomposeefille f
      JOIN amortissement a ON a.idimmobilisation = f.idimmobilisation AND a.etat > 0
      GROUP BY f.idimmobilisationcomposee, a.exercice) t
JOIN immobilisationcomposee_lib g ON g.id = t.idimmobilisationcomposee
WINDOW w AS (PARTITION BY t.idimmobilisationcomposee ORDER BY t.exercice);

INSERT INTO menudynamique (id, libelle, icone, href, rang, niveau, id_pere) VALUES
('MNDNIMMO001', 'Immobilisations', 'domain', NULL, 7, 1, NULL),
('MNDNIMMO010', 'Gestion des immobilisations', 'inventory_2', NULL, 1, 2, 'MNDNIMMO001'),
('MNDNIMMO011', 'Saisie', 'add_box', 'module.jsp?but=immobilisation/immobilisation-saisie.jsp', 1, 3, 'MNDNIMMO010'),
('MNDNIMMO012', 'Liste', 'list_alt', 'module.jsp?but=immobilisation/immobilisation-liste.jsp', 2, 3, 'MNDNIMMO010'),
('MNDNIMMO020', 'Plans d''amortissement', 'calculate', NULL, 2, 2, 'MNDNIMMO001'),
('MNDNIMMO021', 'Plans par immobilisation', 'list_alt', 'module.jsp?but=immobilisation/plan/plan-liste.jsp', 1, 3, 'MNDNIMMO020'),
('MNDNIMMO022', 'Dotations annuelles', 'calendar_month', 'module.jsp?but=immobilisation/plan/amortissement-liste.jsp', 2, 3, 'MNDNIMMO020'),
('MNDNIMMO030', 'Immobilisations composées', 'category', NULL, 3, 2, 'MNDNIMMO001'),
('MNDNIMMO031', 'Composer', 'add_box', 'module.jsp?but=immobilisation/composee/composee-saisie.jsp', 1, 3, 'MNDNIMMO030'),
('MNDNIMMO032', 'Liste', 'list_alt', 'module.jsp?but=immobilisation/composee/composee-liste.jsp', 2, 3, 'MNDNIMMO030');

INSERT INTO usermenu (id, refuser, idmenu, idrole, codeservice, codedir, interdit) VALUES
('UMIMMODG', NULL, 'MNDNIMMO001', 'dg', NULL, NULL, 0),
('UMIMMOCOMPTABLE', NULL, 'MNDNIMMO001', 'comptable', NULL, NULL, 0),
('UMIMMOMANAGER', NULL, 'MNDNIMMO001', 'manager', NULL, NULL, 0),
('UMIMMOCHEFFAB', NULL, 'MNDNIMMO001', 'cheffab', NULL, NULL, 0);

COMMIT;
