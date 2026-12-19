BEGIN;

DELETE FROM usermenu WHERE idmenu LIKE 'MNDNIMMO0%';
DELETE FROM menudynamique WHERE id LIKE 'MNDNIMMO0%';

DROP VIEW amortissementcompose;
DROP VIEW immobilisationcomposee_lib;
DROP VIEW immobilisationcomposeefille_lib;
DROP VIEW immobilisationhistorique_lib;
DROP VIEW amortissement_lib;
DROP VIEW immobilisation_lib;
DROP VIEW immobilisation_saisie;
DROP VIEW immobilisationcategorie;

DROP TABLE immobilisationcomposeefille;
DROP TABLE immobilisationcomposee;
DROP TABLE immobilisationhistorique;
DROP TABLE amortissement;
DROP TABLE immobilisation;

DROP FUNCTION getseqimmobilisationfille();
DROP FUNCTION getseqimmogroupe();
DROP FUNCTION getseqimmohistorique();
DROP FUNCTION getseqimmoamortissement();
DROP FUNCTION getseqimmobilisation();

COMMIT;
