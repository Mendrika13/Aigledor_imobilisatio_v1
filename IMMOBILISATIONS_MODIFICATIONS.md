# Module Immobilisations : fichiers créés et modifiés

## 1. Fichier source existant modifié

| Fichier | Modification | Raison |
|---|---|---|
| `socobis-war/web/assets/js/breadcrumb/breadcrumb-dico.js` | Ajout en fin de dictionnaire des entrées `immobilisation`, `plan`, `amortissement` et `composee` | Les titres et le fil d'Ariane viennent de ce dictionnaire ; sans entrée, l'écran affiche le nom du fichier |

Aucune classe Java existante, aucune JSP existante et aucun JAR n'ont été modifiés.

La construction Ant régénère aussi, comme à chaque exécution, `socobis-war/web/dateBuild.txt` et le contenu de `build-file`.

## 2. Classes créées

Dossier `socobis-ejb/src/java/immobilisation/` :

| Fichier | Raison |
|---|---|
| `Immobilisation.java` | Saisie, contrôles, génération du plan |
| `Amortissement.java` | Validation et annulation des dotations |
| `ImmobilisationHistorique.java` | Trace des modifications |
| `ImmobilisationComposee.java` | Regroupement |
| `ImmobilisationComposeeFille.java` | Composant d'un regroupement |
| `ImmobilisationLib.java`, `AmortissementLib.java`, `ImmobilisationHistoriqueLib.java`, `ImmobilisationComposeeLib.java`, `ImmobilisationComposeeFilleLib.java` | Lecture des vues |
| `AmortissementCompose.java` | Lecture du plan global |

## 3. Écrans créés

Dossier `socobis-war/web/pages/immobilisation/` :

| Fichier | Rôle |
|---|---|
| `immobilisation-saisie.jsp` | Saisie, modification, duplication |
| `immobilisation-liste.jsp` | Liste et recherche |
| `immobilisation-fiche.jsp` | Fiche et actions |
| `inc/plan.jsp` | Plan, validation, annulation |
| `inc/remplacees.jsp` | Anciennes prévisions |
| `inc/historique.jsp` | Historique |
| `plan/plan-liste.jsp` | Plans par immobilisation |
| `plan/amortissement-liste.jsp` | Dotations annuelles |
| `composee/composee-saisie.jsp` | Composition et ajout de composants |
| `composee/composee-liste.jsp` | Liste des groupes |
| `composee/composee-fiche.jsp` | Fiche du groupe |
| `composee/composee-modif.jsp` | Désignation et description |
| `composee/inc/plan-global.jsp` | Plan global |
| `composee/inc/composants.jsp` | Composants et retrait |

Les écrans de liste et de composition masquent le bouton « Exporter » ajouté par le framework, car le module ne doit pas proposer d'export.

## 4. Base de données

| Fichier | Rôle |
|---|---|
| `bdd/2026/2026-12/2026-12-19-module-immobilisations.sql` | Installation |
| `bdd/2026/2026-12/2026-12-19-module-immobilisations-annulation.sql` | Retrait, données du module comprises |

Créés : 5 tables, 8 vues, 5 fonctions, 10 entrées de menu, 4 droits. Le détail est dans `IMMOBILISATIONS_BASE_DE_DONNEES.md`.

L'ancien menu masqué « Gestion Immobilisation » (`ELM000011`), qui pointe vers `/fer/...`, n'a pas été touché.

## 5. Documentation créée

Les six fichiers `IMMOBILISATIONS_*.md` à la racine du projet.

## 6. Déploiement

Le script a été exécuté sur la base locale `aigledor` et l'application a été déployée sur le WildFly local le 19/12/2026.

`apj-core.jar` du projet différait de la version déployée auparavant. Ce déploiement a donc aussi mis en ligne les changements déjà présents dans le JAR du projet, notamment la somme de page.

Une sauvegarde de la base et des sources a été faite avant l'intervention, dans `sauvegarde-avant-immobilisations`, deux niveaux au-dessus de ce dossier.
