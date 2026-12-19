# Module Immobilisations : base de données

Base : PostgreSQL `aigledor`, schéma `public`.
Script : `bdd/2026/2026-12/2026-12-19-module-immobilisations.sql`.
Retrait : `bdd/2026/2026-12/2026-12-19-module-immobilisations-annulation.sql`.

Aucune table existante n'a changé de structure. Seules des lignes ont été ajoutées dans `menudynamique` et `usermenu`.

## 1. Relations

```mermaid
erDiagram
  compta_compte ||--o{ immobilisation : "categorie"
  immobilisation ||--o{ amortissement : "idimmobilisation"
  immobilisation ||--o| immobilisationcomposeefille : "idimmobilisation"
  immobilisationcomposee ||--|{ immobilisationcomposeefille : "idimmobilisationcomposee"
  immobilisation ||..o{ immobilisationhistorique : "sans cle etrangere"
```

## 2. Tables

### `immobilisation`
Raison : les biens ont leur propre cycle de vie, séparé des autres tables du projet.

| Colonne | Type | Nul | Description |
|---|---|---|---|
| id | varchar(50) | non | Clé primaire, `IMM…` |
| code | varchar(50) | non | Code unique |
| designation | varchar(255) | non | Désignation |
| categorie | varchar(50) | oui | Clé étrangère vers `compta_compte(id)` |
| description | varchar(500) | oui | Description |
| dateacquisition | date | non | Acquisition |
| datemiseenservice | date | non | Début de l'amortissement |
| valeuracquisition | numeric(20,2) | non | Valeur d'origine |
| valeurresiduelle | numeric(20,2) | non | Défaut 0 |
| duree | numeric(5,0) | non | Années |
| datesaisie | date | oui | Saisie |
| iduser | varchar(50) | oui | Auteur |
| etat | numeric | non | Défaut 1 |

Contraintes : `immobilisation_pkey`, `immobilisation_code_key` (unique), `immobilisation_categorie_fkey`, `immobilisation_duree_check` (1 à 100), `immobilisation_valeur_check` (valeur > 0, résiduelle entre 0 et la valeur), `immobilisation_date_check` (mise en service ≥ acquisition).

### `amortissement`
Raison : conserver chaque période, son état et les paramètres utilisés au moment du calcul.

| Colonne | Type | Nul | Description |
|---|---|---|---|
| id | varchar(50) | non | Clé primaire, `AMO…` |
| idimmobilisation | varchar(50) | non | Clé étrangère vers `immobilisation(id)` |
| exercice | numeric(4,0) | non | Exercice |
| datedebut, datefin | date | non | Bornes de la période |
| jours | numeric(5,0) | non | Jours en base 360 |
| valeurorigine | numeric(20,2) | non | Valeur d'acquisition retenue |
| valeurresiduelle | numeric(20,2) | non | Résiduelle retenue |
| duree | numeric(5,0) | non | Durée retenue |
| taux | numeric(10,4) | non | Taux annuel |
| baseamortissable | numeric(20,2) | non | Base |
| dotation | numeric(20,2) | non | Dotation |
| cumul | numeric(20,2) | non | Cumul |
| vnc | numeric(20,2) | non | Valeur nette comptable |
| datesaisie | date | oui | Calcul |
| datevalidation | date | oui | Validation |
| iduser | varchar(50) | oui | Auteur |
| etat | numeric | non | 0 remplacé, 1 prévisionnel (défaut), 11 validé |

Contraintes : `amortissement_pkey`, `amortissement_immobilisation_fkey`, `amortissement_montant_check` (dotation ≥ 0, cumul ≤ base, VNC ≥ 0), `amortissement_periode_check` (fin ≥ début, jours > 0).

Index : `amortissement_exercice_unique` (unique sur bien et exercice quand `etat > 0`), `amortissement_exercice_idx`.

### `immobilisationhistorique`
Raison : `historique_valeur`, prévue par le framework, n'existe pas dans cette base.

| Colonne | Type | Nul | Description |
|---|---|---|---|
| id | varchar(50) | non | Clé primaire, `IMH…` |
| idimmobilisation | varchar(50) | non | Bien concerné |
| daty | date | non | Date |
| heure | varchar(50) | oui | Heure |
| iduser | varchar(50) | oui | Utilisateur |
| motif | varchar(500) | oui | Motif |
| details | varchar(3000) | oui | Résumé des changements |
| ancienvaleuracquisition, nouveauvaleuracquisition | numeric(20,2) | oui | Valeur avant et après |
| ancienvaleurresiduelle, nouveauvaleurresiduelle | numeric(20,2) | oui | Résiduelle avant et après |
| ancienduree, nouveauduree | numeric(5,0) | oui | Durée avant et après |
| anciendatemiseenservice, nouveaudatemiseenservice | date | oui | Mise en service avant et après |

Contrainte : `immobilisationhistorique_pkey`. Index : `immobilisationhistorique_immobilisation_idx`. Il n'y a volontairement pas de clé étrangère : l'historique survit à la suppression du bien.

### `immobilisationcomposee`
Raison : décrire un regroupement sans créer un nouveau bien.

| Colonne | Type | Nul | Description |
|---|---|---|---|
| id | varchar(50) | non | Clé primaire, `IMC…` |
| designation | varchar(255) | non | Désignation |
| description | varchar(500) | oui | Description |
| datesaisie | date | oui | Saisie |
| iduser | varchar(50) | oui | Auteur |
| etat | numeric | non | Défaut 1 |

Contrainte : `immobilisationcomposee_pkey`.

### `immobilisationcomposeefille`
Raison : relier les biens existants au groupe sans les modifier.

| Colonne | Type | Nul | Description |
|---|---|---|---|
| id | varchar(50) | non | Clé primaire, `ICF…` |
| idimmobilisationcomposee | varchar(50) | non | Clé étrangère vers le groupe |
| idimmobilisation | varchar(50) | non | Clé étrangère vers le bien, unique |

Contraintes : `immobilisationcomposeefille_pkey`, `immobilisationcomposeefille_immobilisation_key` (un seul groupe par bien), `immobilisationcomposeefille_composee_fkey`, `immobilisationcomposeefille_immobilisation_fkey`. Index : `immobilisationcomposeefille_composee_idx`.

## 3. Règles de suppression

Les clés étrangères n'ont pas de cascade : PostgreSQL refuse de supprimer une ligne encore référencée. Le code supprime lui-même, dans la transaction, les prévisions d'un bien non validé ou les liens d'un groupe dissous.

## 4. Vues

| Vue | Dépend de | Rôle |
|---|---|---|
| `immobilisationcategorie` | `compta_compte` | Comptes commençant par 20 ou 212 à 218 |
| `immobilisation_saisie` | `immobilisation` | Formulaire, avec une colonne `motif` vide |
| `immobilisation_lib` | `immobilisation`, `immobilisationcategorie`, `amortissement`, tables de groupe | Biens, cumul validé, VNC, groupe |
| `amortissement_lib` | `amortissement`, `immobilisation`, `immobilisationcomposeefille` | Périodes avec libellés |
| `immobilisationhistorique_lib` | `immobilisationhistorique`, `utilisateur` | Historique avec nom |
| `immobilisationcomposeefille_lib` | `immobilisationcomposeefille`, `immobilisation_lib` | Composants |
| `immobilisationcomposee_lib` | `immobilisationcomposee`, `immobilisationcomposeefille_lib` | Totaux du groupe et durée maximale |
| `amortissementcompose` | `immobilisationcomposeefille`, `amortissement`, `immobilisationcomposee_lib` | Plan global par exercice |

`taux` a 2 décimales dans `immobilisation_lib` et 4 dans `amortissement`. C'est un écart d'affichage sans effet sur le calcul.

## 5. Séquences et fonctions

Les séquences existaient ; seules les fonctions ont été créées. Les compteurs n'ont pas été remis à zéro, donc les premiers numéros ne commencent pas à 1.

| Fonction | Séquence | Préfixe |
|---|---|---|
| `getseqimmobilisation` | `seq_immobilisation` | IMM |
| `getseqimmoamortissement` | `seq_immo_amortissement` | AMO |
| `getseqimmohistorique` | `seq_immohistorique` | IMH |
| `getseqimmogroupe` | `seq_immo_groupe` | IMC |
| `getseqimmobilisationfille` | `seq_immobilisationfille` | ICF |

## 6. Menu et droits

Dix lignes dans `menudynamique` : `MNDNIMMO001`, `010`, `011`, `012`, `020`, `021`, `022`, `030`, `031`, `032`.

Quatre lignes dans `usermenu` : `UMIMMODG`, `UMIMMOCOMPTABLE`, `UMIMMOMANAGER`, `UMIMMOCHEFFAB`. La base n'a pas de rôle `admin` : le compte `admin` a le rôle `dg` et `Jean` le rôle `cheffab`.

## 7. Dépendances

Le module lit `compta_compte`, `compta_exercice` et `utilisateur`. Un compte utilisé comme catégorie ne peut plus être supprimé.
