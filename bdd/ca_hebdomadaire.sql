DROP VIEW IF EXISTS ca_hebdomadaire;

CREATE VIEW ca_hebdomadaire AS
WITH ca AS (
    SELECT
        EXTRACT(ISOYEAR FROM daty)::integer AS annee,
        EXTRACT(WEEK FROM daty)::integer AS semaine,
        MIN(daty)::date AS debutsemaine,
        MAX(daty)::date AS finsemaine,
        SUM(montant)::numeric(38, 2) AS montant
    FROM ca_jour_details_ca
    GROUP BY
        EXTRACT(ISOYEAR FROM daty),
        EXTRACT(WEEK FROM daty)
),
ventes AS (
    SELECT
        EXTRACT(ISOYEAR FROM daty)::integer AS annee,
        EXTRACT(WEEK FROM daty)::integer AS semaine,
        SUM(nb)::integer AS nombreventes
    FROM vente_ca
    WHERE daty IS NOT NULL
    GROUP BY
        EXTRACT(ISOYEAR FROM daty),
        EXTRACT(WEEK FROM daty)
)
SELECT
    ca.annee,
    ca.semaine,
    ca.debutsemaine,
    ca.finsemaine,
    ca.montant,
    COALESCE(ventes.nombreventes, 0) AS nombreventes
FROM ca
LEFT JOIN ventes
    ON ventes.annee = ca.annee
    AND ventes.semaine = ca.semaine;