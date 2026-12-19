# Module Immobilisations : tests

Tests exécutés le 19/12/2026 avec le compte Jean.

## 1. Environnement

- Les tests qui écrivent des données ont été faits sur une **copie temporaire** de la base et un WildFly séparé, pour ne rien ajouter dans `aigledor`.
- Le déploiement réel a été contrôlé en lecture seule.

## 2. Synthèse

| Série | Exécutés | Réussis | Remarque |
|---|---|---|---|
| Métier, par `UserEJBBean` | 56 | 56 | |
| Écrans, par requêtes HTTP | 50 | 49 | Voir 4.1 |
| Navigateur Chrome sans fenêtre | 25 | 23 | Voir 4.2 et 4.3 |
| Ouverture du menu par clic | 1 | 1 | Six liens visibles et corrects |
| Écrans existants du menu | 80 | 74 sans alerte | Voir section 5 |
| Déploiement réel, lecture seule | 10 | 10 | 6 écrans du module, menu, 3 écrans existants |
| Script SQL sur la copie | 3 | 3 | Installation, retrait, réinstallation |

## 3. Scénarios

### Calcul

| Scénario | Données | Attendu | Obtenu | Statut |
|---|---|---|---|---|
| Durée 3 ans | 6 000 000, 01/01/2024 | 3 × 2 000 000, VNC 0 | Identique | Réussi |
| Durée 5 ans | 10 000 000, 01/01/2024 | 5 × 2 000 000, VNC 0 | Identique | Réussi |
| Prorata en milieu d'année | 6 000 000, 3 ans, 01/07/2026 | 1 M, 2 M, 2 M, 1 M ; fin le 30/06/2029 | Identique | Réussi |
| Prorata au jour | 3 600 000, 1 an, 17/03/2026 | 2 840 000 (284 j) et 760 000 (76 j) | Identique | Réussi |
| Mise en service le 31/12 | 31/12/2025, 1 an | 1 jour puis 359 jours | Identique | Réussi |
| Exercice débutant en juillet | 3 600 000, 1 an, 01/10/2026 | 270 j : 2 700 000 ; 90 j : 900 000 | Identique | Réussi |
| Avant le début du nouvel exercice | 01/02/2026, 1 an | 2025 : 150 j ; 2026 : 210 j | Identique | Réussi |
| Recalcul après changement d'exercice | Bouton Recalculer | 90 j puis 270 j | Identique | Réussi |
| Arrondi | 10 000 000, 3 ans | 3 333 333,33 deux fois puis 3 333 333,34 | Identique | Réussi |
| Valeur résiduelle | 1 000 000, résiduelle 100 000, 3 ans | 300 000 par an, VNC finale 100 000 | Identique | Réussi |

### Saisie

| Scénario | Attendu | Obtenu | Statut |
|---|---|---|---|
| Code vide | Code égal à l'identifiant | Identique | Réussi |
| Durée nulle ou négative | Refus | Refus avec message | Réussi |
| Durée 2,5 dans le formulaire | Envoi bloqué | Envoi bloqué | Réussi |
| Valeur négative, résiduelle négative ou trop grande | Refus | Refus avec message | Réussi |
| Désignation ou date absente | Refus | Refus avec message | Réussi |
| Mise en service avant acquisition | Refus | Refus avec message | Réussi |
| Code en double | Refus | Refus avec message | Réussi |
| Accents et apostrophes | Conservés | Conservés | Réussi |
| Duplication depuis la fiche | Nouveau bien | Nouveau bien | Réussi |

### Validation et annulation

| Scénario | Attendu | Obtenu | Statut |
|---|---|---|---|
| Validation d'un exercice, puis de deux ensemble | État VALIDE | Identique | Réussi |
| Validation hors ordre | Refus | Refus | Réussi |
| Double validation, seule ou par lot | Refus | Refus | Réussi |
| Doublon forcé directement en base | Refus par l'index unique | Refus | Réussi |
| Exercice futur | Refus | Refus | Réussi |
| Annulation de la dernière dotation | Retour en prévision | Identique | Réussi |
| Annulation d'une dotation antérieure | Refus | Refus | Réussi |
| Annulation d'une prévision | Refus | Refus | Réussi |
| Annulation sur exercice clôturé | Refus | Refus | Réussi |

### Modification et suppression

| Scénario | Attendu | Obtenu | Statut |
|---|---|---|---|
| Durée 3 vers 5 ans, 2024 validé | 2024 intact, puis 4 × 1 000 000 | Identique | Réussi |
| Anciennes prévisions | 2 lignes conservées | 2 | Réussi |
| Historique | Utilisateur, motif, avant et après | Identique | Réussi |
| Paramètre modifié sans motif | Refus | Refus | Réussi |
| Date de mise en service après validation | Refus | Refus | Réussi |
| Base inférieure au cumul, durée insuffisante | Refus | Refus | Réussi |
| Désignation seule | Plan inchangé | Inchangé | Réussi |
| Suppression sans dotation validée | Bien et prévisions supprimés | Identique | Réussi |
| Suppression avec dotation validée ou bien regroupé | Refus | Refus | Réussi |

### Immobilisations composées

| Scénario | Attendu | Obtenu | Statut |
|---|---|---|---|
| A 6 M/3 ans et B 10 M/5 ans | 4 M, 4 M, 4 M, 2 M, 2 M ; VNC finale 0 | Identique | Réussi |
| Nombre de dotations enregistrées | Inchangé par le regroupement | Inchangé | Réussi |
| Durées individuelles | 3 et 5 conservées | Identique | Réussi |
| Un seul bien ou bien déjà groupé | Refus | Refus | Réussi |
| Ajout puis retrait d'un composant | 3 puis 2 composants | Identique | Réussi |
| Retrait sous deux composants | Refus | Refus | Réussi |
| Dissolution | Biens et plans conservés | Identique | Réussi |

### Consultation

Réussis : recherche par code, filtre par dates, par années et par état, tri des colonnes dans un onglet, liens vers les fiches, listes des plans et des groupes, titres des écrans, absence du bouton Exporter.

## 4. Tests non réussis et explication

### 4.1 Retour sur la fiche après création d'un groupe (HTTP)
`apresMultiple.jsp`, JSP existante, écrit deux redirections successives et la seconde ne contient pas l'identifiant. Le test HTTP, qui suivait la seconde, a échoué. Dans Chrome, les 5 créations essayées ont toutes ouvert la bonne fiche. Les autres navigateurs n'ont pas été essayés. Si la fiche s'ouvre vide, le groupe est tout de même enregistré et visible dans la liste.

### 4.2 Détection du menu
Le test cherchait le libellé complet alors que la barre affiche « Immobilisa… ». Le menu a ensuite été ouvert par clic et ses six liens ont été vérifiés.

### 4.3 Erreurs JavaScript dans la console
Quatre messages sont apparus sans empêcher les actions testées. Trois (`defaults`, `io`, `formaterAvecSeparateurMillier`) apparaissent aussi sur l'écran existant de saisie des ventes. Le quatrième (`checkbox is not defined`) vient du champ numérique généré par le framework ; il n'a pas été recherché sur d'autres écrans.

## 5. Écrans existants

80 écrans du menu ont été ouverts, sans y enregistrer de données. Six ont donné une alerte :

| Écran | Constat |
|---|---|
| `achat/achat-analyse-fournisseur.jsp`, `facturefournisseur/achat-analyse.jsp`, `vente/vente-analyse-client.jsp` | Fausse alerte : le texte fait partie du JavaScript de la page |
| `cloturecaisse/cloturecaisse-liste.jsp`, `cloturecaisse/cloturecaisse-saisie.jsp` | JSP absentes du projet |
| `vente/analyse/graphe-ca-annuel.jsp` | Total trop grand pour un entier |

Le module ne touche à aucun de ces écrans. Ils n'ont pas été corrigés, et l'ancien déploiement n'a pas été relancé pour comparaison.

## 6. Limites connues

- Une date impossible envoyée sans le calendrier, comme 31/02/2024, est convertie en 02/03/2024 par le framework.
- Valider sans cocher de ligne affiche « Une erreur est survenue », message général de `apresMultiple.jsp`.
- Une durée décimale est bloquée par le formulaire, mais une requête envoyée sans celui-ci serait tronquée à l'entier.

## 7. Non testé

- Saisie réelle dans la base `aigledor`.
- Connexion avec les rôles `dg`, `comptable` et `manager`.
- Utilisation simultanée par plusieurs utilisateurs.
- Grand volume de données.
- Navigateurs autres que Chrome, et affichage mobile.
- Enregistrement de données dans les modules existants après le déploiement.
