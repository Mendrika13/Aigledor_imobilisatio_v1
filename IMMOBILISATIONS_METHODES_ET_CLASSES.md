# Module Immobilisations : classes et méthodes

Package : `immobilisation`, dans `socobis-ejb/src/java/immobilisation/`.

Conventions : `u` est l'identifiant de l'utilisateur et `c` la connexion de la transaction en cours. Toutes les méthodes citées peuvent lever une `Exception`, dont le message s'affiche à l'écran, sauf les accesseurs, les constructeurs simples et les calculs purs. Les messages sont sans accent ni apostrophe, car le projet compile en ISO-8859-1 et les JSP d'action les insèrent dans du JavaScript.

Chaque classe possède un constructeur qui fixe le nom de sa table ou de sa vue, et des accesseurs `get`/`set` simples pour ses champs. Les classes qui déclarent un identifiant ont aussi `getTuppleID()` (valeur de `id`) et `getAttributIDName()` (`"id"`), exigés par `ClassMAPTable`.

## 1. Héritage

```mermaid
classDiagram
  ClassMAPTable <|-- ClassUser
  ClassUser <|-- ClassEtat
  ClassEtat <|-- ClassMere
  ClassEtat <|-- Immobilisation
  ClassEtat <|-- Amortissement
  ClassMere <|-- ImmobilisationComposee
  ClassEtat <|-- ClassFille
  ClassFille <|-- ImmobilisationComposeeFille
  ClassMAPTable <|-- ImmobilisationHistorique
  ClassMAPTable <|-- AmortissementCompose
  Immobilisation <|-- ImmobilisationLib
  Amortissement <|-- AmortissementLib
  ImmobilisationHistorique <|-- ImmobilisationHistoriqueLib
  ImmobilisationComposee <|-- ImmobilisationComposeeLib
  ImmobilisationComposeeFille <|-- ImmobilisationComposeeFilleLib
```

## 2. `Immobilisation`

Table `immobilisation`. Porte la saisie, les contrôles et la génération du plan. Le champ `motif` n'est pas stocké ici : il alimente l'historique.

| Méthode | Paramètres | Retour | Rôle, validations et exceptions |
|---|---|---|---|
| `construirePK` | `c` | – | Identifiant `IMM…` par `getseqimmobilisation` |
| `calculerValeurAmortissable` | – | `double` | Valeur d'acquisition moins valeur résiduelle, 2 décimales |
| `calculerTaux` | – | `double` | 100 / durée, 4 décimales |
| `controler` | `c` | – | Désignation, dates, valeurs, durée, puis `controlerCode` |
| `controlerCode` (privée) | `c` | – | Refuse un code déjà utilisé par un autre bien |
| `normaliser` (privée) | – | – | Supprime les espaces autour du code et de la désignation, arrondit les valeurs |
| `createObject` | `u`, `c` | `ClassMAPTable` | Normalise, crée l'identifiant, complète le code, insère, appelle `genererPlan` |
| `charger` | `c` | `Immobilisation` | Relit la version en base ; exception si introuvable |
| `getAmortissements` | `etatRecherche`, `c` | `Amortissement[]` | Périodes du bien dans un état donné, triées par exercice |
| `estParametreModifie` (privée) | `ancien` | `boolean` | Vrai si valeur, résiduelle, durée ou mise en service change |
| `controlerParametres` (privée) | `ancien`, `valides` | – | Motif obligatoire ; protège les périodes validées |
| `updateObject` | `u`, `c` | `int` | Contrôle, met à jour, trace, régénère le plan si nécessaire |
| `changeState` | `acte`, `u`, `c` | – | Accepte `recalculer` ; sinon exception « Action inconnue » |
| `compterJours` (privée) | `periodes` | `int` | Somme des jours |
| `genererPlan` | `u`, `c` | – | Remplace les prévisions puis recrée les périodes restantes |
| `creerPrevision` (privée) | exercice, dates, jours, dotation, cumul, `u`, `c` | – | Enregistre une période à l'état 1 |
| `trouverDebutExercice` (privée) | `annee`, `exercices` | `LocalDate` | Premier jour de l'exercice selon `mois_debut` |
| `trouverExercice` (privée) | `date`, `exercices` | `int` | Exercice contenant la date |
| `compterJours360` (privée) | `debut`, `finExclue` | `int` | Jours en base 360 |
| `deleteToTableWithHisto` | `u`, `c` | `int` | Refuse si dotation validée ou bien regroupé ; supprime les prévisions puis le bien |
| `controleAnnule` | `c` | – | Toujours refusé |
| `validerObject` | `u`, `c` | `Object` | Toujours refusé : la validation porte sur les dotations |

## 3. `Amortissement`

Table `amortissement`. Une ligne par bien et par exercice.

| Méthode | Paramètres | Retour | Rôle, validations et exceptions |
|---|---|---|---|
| `construirePK` | `c` | – | Identifiant `AMO…` par `getseqimmoamortissement` |
| `charger` (privée) | `c` | `Amortissement` | Relit la ligne ; exception si introuvable |
| `chercherPeriodes` (privée) | `condition`, `c` | `Amortissement[]` | Autres périodes du même bien |
| `validerObject` | `u`, `c` | `Object` | Refuse un doublon, une prévision remplacée, un exercice non commencé ou un exercice antérieur non validé ; fixe la date de validation |
| `controlerAnnulationVisa` | `c` | – | Exige une dotation validée, la dernière, sur un exercice non clôturé ; efface la date de validation |
| `remplacer` | `u`, `c` | – | Passe la prévision à l'état 0 |
| `updateObject` | `u`, `c` | `int` | Toujours refusé |
| `controlerDelete` | `c` | – | Toujours refusé |
| `controleAnnule` | `c` | – | Toujours refusé |

## 4. `ImmobilisationHistorique`

Table `immobilisationhistorique`.

| Méthode | Paramètres | Retour | Rôle |
|---|---|---|---|
| `construirePK` | `c` | – | Identifiant `IMH…` par `getseqimmohistorique` |
| `comparer` (privée) | `libelle`, `ancien`, `nouveau` | `String` | Texte « libellé : avant -> après », vide si identique |
| `tracer` | `ancien`, `nouveau`, `u`, `c` | – | Enregistre les différences ; ne fait rien s'il n'y en a pas |
| `updateObject` | `u`, `c` | `int` | Toujours refusé |
| `controlerDelete` | `c` | – | Toujours refusé |

## 5. `ImmobilisationComposee`

Table `immobilisationcomposee`, objet mère.

| Méthode | Paramètres | Retour | Rôle, validations et exceptions |
|---|---|---|---|
| `construirePK` | `c` | – | Identifiant `IMC…` par `getseqimmogroupe` |
| `controlerDesignation` (privée) | – | – | Désignation obligatoire |
| `controler` | `c` | – | Désignation et au moins deux composants |
| `createObject` | `u`, `c` | `ClassMAPTable` | Fixe la date de saisie et crée le groupe avec ses composants |
| `updateObject` | `u`, `c` | `int` | Modifie désignation et description ; conserve état, auteur et date |
| `deleteToTableWithHisto` | `u`, `c` | `int` | Dissout : supprime les liens puis le groupe, pas les biens |
| `controleAnnule`, `validerObject` | `c` ; `u`, `c` | – ; `Object` | Toujours refusés |

## 6. `ImmobilisationComposeeFille`

Table `immobilisationcomposeefille`, lien entre un groupe et un bien.

| Méthode | Paramètres | Retour | Rôle, validations et exceptions |
|---|---|---|---|
| `construirePK` | `c` | – | Identifiant `ICF…` par `getseqimmobilisationfille` |
| `getLiaisonMere`, `getNomClasseMere` | – | `String` | Liaison attendue par `ClassFille` |
| `controler` | `c` | – | Le bien existe et n'est dans aucun groupe |
| `updateObject` | `u`, `c` | `int` | Toujours refusé |
| `controlerDelete` | `c` | – | Refuse de descendre sous deux composants |

## 7. Classes de lecture

Elles ajoutent à leur parent les colonnes calculées par les vues et n'ont que des accesseurs, hors constructeur.

| Classe | Vue | Utilisation |
|---|---|---|
| `ImmobilisationLib` | `immobilisation_lib` | Listes, fiche, choix des composants |
| `AmortissementLib` | `amortissement_lib` | Plans, dotations, anciennes prévisions |
| `ImmobilisationHistoriqueLib` | `immobilisationhistorique_lib` | Historique avec nom de l'utilisateur |
| `ImmobilisationComposeeLib` | `immobilisationcomposee_lib` | Liste et fiche des groupes |
| `ImmobilisationComposeeFilleLib` | `immobilisationcomposeefille_lib` | Composants |
| `AmortissementCompose` | `amortissementcompose` | Plan global |

## 8. Éléments existants réutilisés

| Élément | Usage |
|---|---|
| `CGenUtil.rechercher`, `getById` | Lecture |
| `ClassMAPTable.preparePk`, `makePK` | Identifiants |
| `updateToTableWithHisto`, `deleteToTable`, `deleteToTableWithHisto` | Écriture et historique général |
| `UserEJBBean.createObject`, `updateObject`, `deleteObject`, `validerObjectMultiple`, `annulerVisa`, `changeState` | Transactions et droits |
| `UserEJBBean.createObjectMultiple`, `createObjectFilleMultiple` | Création d'un groupe, ajout de composants |
| `PageInsert`, `PageUpdate`, `PageConsulte`, `PageRecherche`, `Liste` | Écrans |
| `PageRecherche.setOrdre` | Tri par défaut, remplacé par le tri de l'utilisateur |
| `apresTarif.jsp`, `apresMultiple.jsp` | Actions |
| Fenêtre de confirmation de `elements/js.jsp` | Suppression et annulation |
| `ConstanteEtat`, `Utilitaire`, `ComptaExercice` | États, formats, exercices |
