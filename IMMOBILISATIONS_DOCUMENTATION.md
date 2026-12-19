# Module Immobilisations : documentation générale

## 1. Objet

Le module gère les immobilisations et leurs amortissements **linéaires** dans l'application existante. Il utilise la même base PostgreSQL (`aigledor`), la même connexion, le même menu et le même framework APJ que les autres modules. Il ne produit ni export ni écriture comptable.

| Document | Contenu |
|---|---|
| `IMMOBILISATIONS_REGLES_METIER.md` | Règles de calcul, de validation et de modification |
| `IMMOBILISATIONS_METHODES_ET_CLASSES.md` | Classes et méthodes |
| `IMMOBILISATIONS_BASE_DE_DONNEES.md` | Tables, vues, contraintes |
| `IMMOBILISATIONS_MODIFICATIONS.md` | Fichiers créés ou modifiés |
| `IMMOBILISATIONS_TESTS.md` | Tests exécutés et limites |

## 2. Accès

Menu **Immobilisations**, visible pour les rôles `dg`, `comptable`, `manager` et `cheffab`.

| Sous-menu | Entrée | Écran |
|---|---|---|
| Gestion des immobilisations | Saisie | `immobilisation/immobilisation-saisie.jsp` |
| | Liste | `immobilisation/immobilisation-liste.jsp` |
| Plans d'amortissement | Plans par immobilisation | `immobilisation/plan/plan-liste.jsp` |
| | Dotations annuelles | `immobilisation/plan/amortissement-liste.jsp` |
| Immobilisations composées | Composer | `immobilisation/composee/composee-saisie.jsp` |
| | Liste | `immobilisation/composee/composee-liste.jsp` |

Le menu est mis en cache par l'application et par la session : après l'installation, il faut redémarrer le serveur puis se reconnecter.

## 3. Utilisation

### Enregistrer une immobilisation
1. Ouvrir **Saisie** et renseigner la désignation, la catégorie, les dates, les valeurs et la durée en années entières.
2. Laisser le code vide pour qu'il reprenne l'identifiant.
3. Enregistrer. Le plan complet est généré et la fiche s'ouvre.

### Valider les dotations
1. Ouvrir la fiche, onglet **Plan d'amortissement**.
2. Cocher un ou plusieurs exercices, du plus ancien au plus récent, puis **Valider les dotations cochées**.
3. En cas d'erreur, **Annuler la dernière validation** annule uniquement la dernière dotation validée.

### Modifier une immobilisation
**Modifier** ouvre le formulaire prérempli. Le motif est obligatoire si la valeur, la valeur résiduelle, la durée ou la date de mise en service change. Les dotations validées sont conservées et la suite du plan est recalculée. Les onglets **Anciennes prévisions** et **Historique des modifications** gardent la trace.

**Recalculer les prévisions** régénère les périodes non validées, par exemple après un changement du mois de début d'exercice.

### Supprimer une immobilisation
Possible seulement si aucune dotation n'est validée et si le bien n'appartient à aucun regroupement.

### Composer une immobilisation
1. Ouvrir **Composer**, donner une désignation et cocher au moins deux biens.
2. La fiche affiche le plan global (dotation de chaque composant, total, cumul, VNC) et les composants.
3. Il est possible d'ajouter ou de retirer un composant, de modifier la désignation ou de **dissoudre** le regroupement. La dissolution conserve les biens et leurs plans.

### Rechercher
Les listes se filtrent par code, désignation, catégorie ou période de mise en service. Les dotations annuelles se filtrent par immobilisation, intervalle d'années et état.

## 4. Architecture

```mermaid
flowchart LR
  N[Navigateur] --> M[module.jsp]
  M --> L[JSP de liste et de fiche]
  M --> F[JSP de saisie]
  F --> T[apresTarif.jsp / apresMultiple.jsp]
  T --> U[UserEJBBean]
  U --> C[Classes du package immobilisation]
  C --> D[(PostgreSQL aigledor)]
  L --> G[PageRecherche / PageConsulte / CGenUtil]
  G --> V[Vues *_lib]
  V --> D
```

Les JSP d'action, `UserEJBBean` et les classes `affichage` existaient déjà. Le module ajoute ses classes métier, ses JSP, ses tables et ses vues.

## 5. Cheminements

### Création

```mermaid
sequenceDiagram
  participant S as immobilisation-saisie.jsp
  participant A as apresTarif.jsp
  participant U as UserEJBBean
  participant I as Immobilisation
  participant B as Base
  S->>A: acte=insert
  A->>U: createObject
  U->>I: createObject
  I->>I: normaliser, controler
  I->>B: insertion immobilisation
  I->>I: genererPlan
  I->>B: insertion des amortissements (etat 1)
  A-->>S: ouverture de la fiche
```

### Validation

```mermaid
sequenceDiagram
  participant P as inc/plan.jsp
  participant A as apresMultiple.jsp
  participant U as UserEJBBean
  participant M as Amortissement
  P->>A: acte=validerMultiple, ids
  A->>U: validerObjectMultiple
  U->>M: validerObject pour chaque exercice
  M->>M: doublon, ordre, exercice commence
  M-->>A: etat 11 et date de validation, ou exception
```

### États d'une dotation

```mermaid
stateDiagram-v2
  [*] --> Previsionnel: generation du plan
  Previsionnel --> Valide: validation
  Valide --> Previsionnel: annulation de la derniere
  Previsionnel --> Remplace: recalcul
```

| État | Valeur | Libellé |
|---|---|---|
| Remplacé | 0 | REMPLACE |
| Prévisionnel | 1 | PREVISIONNEL |
| Validé | 11 | VALIDE |

## 6. Installation

1. Sauvegarder la base.
2. Exécuter `bdd/2026/2026-12/2026-12-19-module-immobilisations.sql`.
3. Lancer la cible `deploy` de `build-aigledor.xml`.
4. Redémarrer WildFly et se reconnecter.

Le script `2026-12-19-module-immobilisations-annulation.sql` retire le module. **Il supprime aussi toutes les données saisies dans le module.**
