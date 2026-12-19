# Somme de la page sur toutes les listes

## Objectif

Afficher automatiquement le récapitulatif de la page pour toutes les pages utilisant
`PageRecherche.creerObjetPage(..., String[] colSom)` et les colonnes déclarées dans
`colSomme`.

## Modifications

- `classe_cree/apj-core/affichage/PageRecherche.java`
  - Ajout de l'import `bean.AdminGen`.
  - Ajout du champ `enteteRecapPage`.
  - Ajout des méthodes `setEnteteRecapPage` et `getEnteteRecapPage`.
  - Ajout de `makeTableauRecapPage`.
  - Ajout de la méthode statique `calculSommePage(ClassMAPTable[], String[])`,
    qui centralise le calcul avec `AdminGen.calculSommeDouble`.
  - Ajout de `ajouterRecapSommePage(...)`, partagé avec les autres moteurs de
    listes paginées.
  - Qualification explicite des types `bean.Champ` et `affichage.Champ` afin de
    correspondre aux signatures réelles des classes présentes dans
    `apj-core.jar`.
  - Appel de `makeTableauRecapPage` dans les surcharges de `creerObjetPage`,
    y compris celle sans colonnes de somme.
  - Calcul des totaux avec `AdminGen.calculSommeDouble(lignesPage, colSomme)`.
  - Ajout du tableau « Somme de la page » au HTML du récapitulatif global déjà
    affiché par les JSP.
  - Erreur explicite si les entêtes personnalisées ont une taille incompatible ou
    si le calcul retourne `null`.
- `classe_cree/apj-core/affichage/PageRechercheGroupe.java`,
  `PageRechercheMultiple.java` et `PageRechercheChoix.java`
  - Appel du récapitulatif commun après le rendu de leurs résultats paginés.
  - Qualification des types `bean.Champ` et `affichage.Champ` pour compiler les
    sources décompilées avec les API du JAR.
- `socobis-war/web/pages/vente/vente-liste.jsp`
  - Conservation des entêtes françaises spécifiques via
    `setEnteteRecapPage`.
  - Suppression de la boucle manuelle de calcul.
  - Suppression du tableau de page créé directement dans la JSP.
  - Le récapitulatif est maintenant affiché avec le récapitulatif global de
    `PageRecherche`.
- `build-apj-core-page.xml`
  - Cible ANT `patch-page-recherche`.
  - Compilation Java 8 des classes communes de récapitulatif.
  - Mise à jour de `build-file/lib/apj-core.jar` et synchronisation de
    `build-file/socobis_war/WEB-INF/lib/apj-core.jar`.

## Fichiers et pages concernés

### Modifiés dans l'implémentation déjà réalisée

- `classe_cree/apj-core/affichage/PageRecherche.java` : moteur standard ; calcule
  les sommes de la page et ajoute le tableau récapitulatif au récapitulatif global.
  Il reprend aussi la taille de page configurée lorsque `npp` n'est pas défini.
- `classe_cree/apj-core/affichage/PageRechercheGroupe.java` : applique le même
  récapitulatif aux listes paginées regroupées.
- `classe_cree/apj-core/affichage/PageRechercheMultiple.java` : applique le
  récapitulatif aux résultats paginés multiples.
- `classe_cree/apj-core/affichage/PageRechercheChoix.java` : applique le
  récapitulatif aux listes paginées avec choix de colonnes.
- `classe_cree/apj-core/affichage/PageUpdateMultiple.java` : raccorde les
  formulaires à lignes éditables au nouveau récapitulatif interactif. Les types
  `bean.Champ` et `affichage.Champ` sont qualifiés pour compiler la source.
- `classe_cree/apj-core/affichage/FormulaireSommePage.java` : nouvelle classe
  commune qui affiche et recalcule les sommes des lignes éditables prises en
  charge.
- `socobis-war/web/pages/vente/vente-liste.jsp` : seule JSP de liste adaptée
  directement ; conserve ses libellés français et retire son calcul local en
  boucle au profit du moteur commun.
- `build-apj-core-page.xml` : compile les six classes communes ciblées et
  synchronise les deux JAR.
- `SommePageAll.md` : documente les changements et les commandes de compilation.

### JSP couvertes sans modification individuelle

Toutes les listes utilisant `PageRecherche`, `PageRechercheGroupe`,
`PageRechercheMultiple` ou `PageRechercheChoix` héritent du récapitulatif via
ces classes communes. Par exemple,
`socobis-war/web/pages/facturefournisseur/facturefournisseur-liste.jsp` déclare
ses colonnes de somme et bénéficie du correctif de taille de page par défaut ;
son JSP n'a pas été modifié.

Les formulaires à lignes éditables couverts par `PageUpdateMultiple` et
`FormulaireSommePage` sont :

- `socobis-war/web/pages/bondecommande/bondecommande-modif.jsp` : somme des
  quantités et montants des lignes de commande.
- `socobis-war/web/pages/vente/bondecommande/bondecommande-modif.jsp` : même
  récapitulatif pour les lignes de commande de vente.
- `socobis-war/web/pages/bondelivraison-client/bondelivraison-client-modif.jsp` :
  somme des quantités des lignes de livraison.
- `socobis-war/web/pages/encaissement/encaissement-details-modif.jsp` : somme
  des montants des détails d'encaissement.

Ces JSP sont couvertes par les classes communes ; elles n'ont pas été modifiées
directement.

### Pages couvertes par les classes communes

Le récapitulatif est ajouté par `PageUpdateMultiple` et `FormulaireSommePage`,
sans modification directe de ces JSP :

- `socobis-war/web/pages/bondecommande/bondecommande-modif.jsp`
- `socobis-war/web/pages/vente/bondecommande/bondecommande-modif.jsp`
- `socobis-war/web/pages/bondelivraison-client/bondelivraison-client-modif.jsp`
- `socobis-war/web/pages/encaissement/encaissement-details-modif.jsp`

Les colonnes sommées sont limitées aux champs métier configurés pour les classes
de lignes concernées : `quantite` et `montant` pour les bons de commande,
`quantite` pour les bons de livraison, et `montant` pour les détails
d'encaissement. Le total est recalculé après modification, ajout par duplication
ou suppression d'une ligne. Les montants sont agrégés tels qu'affichés, sans
séparation par devise.

Pour les listes paginées, le récapitulatif n'apparaît que si la page contient au
moins le nombre configuré d'éléments et qu'une page suivante existe. Il est donc
masqué sur toute dernière page, même pleine, et sur toute page plus courte que
la taille configurée. Si une liste n'a pas de colonnes `colSomme`, le
récapitulatif indique seulement le nombre de lignes ; aucune colonne numérique
n'est devinée.

La taille de page utilisée par ce contrôle reprend maintenant `Parametre.getNbParPage()`
lorsqu'un JSP ne définit pas explicitement `npp`. Cela aligne le récapitulatif sur
la pagination réelle et évite de masquer toutes les sommes parce que la taille
transmise au moteur commun vaut `0` (notamment dans les listes de factures).

Les sommes monétaires sont également converties en EUR selon la devise de chaque
ligne, avec le dernier taux daté au plus tard aujourd'hui. Les règles et le guide
de test sont détaillés dans [devise.md](./devise.md) ; les quantités et autres
valeurs non monétaires restent inchangées.

### Tableaux personnalisés sans pagination

Ces pages construisent elles-mêmes un tableau, sans moteur de pagination commun.
Elles ne possèdent donc pas de page intermédiaire à totaliser ; selon la règle
confirmée, le récapitulatif de page n'est pas affiché lorsqu'il n'existe pas de
page suivante :

- `socobis-war/web/pages/paie/avance/remboursement-modif.jsp`
  - Tableau de saisie personnalisé sans pagination ; aucun récapitulatif de page
    n'est ajouté.
- `socobis-war/web/pages/vente/planPaiement-saisie.jsp`
  - Tableau personnalisé sans pagination ; aucun récapitulatif de page n'est
    ajouté.
- `socobis-war/web/pages/inventaire/fiche-inventaire.jsp`
  - Tableau personnalisé sans pagination ; aucun récapitulatif de page n'est
    ajouté.
- `socobis-war/web/pages/produits/as-recette.jsp`
  - Tableau personnalisé sans pagination ; aucun récapitulatif de page n'est
    ajouté.

Les formulaires de saisie, fiches et rapports qui ne sont pas des listes
pertinentes ne sont pas inclus automatiquement. En particulier, le rapport
`vente/stat/cajourdetail.jsp` possède déjà ses totaux et moyennes.

## Fonction ajoutée

`PageRecherche.makeTableauRecapPage()` :

1. Vérifie que les colonnes de somme et les données de page existent.
2. Utilise les entêtes personnalisées ou génère les entêtes localisées.
3. Appelle `AdminGen.calculSommeDouble`.
4. Formate le nombre de lignes et les sommes.
5. Concatène le tableau de page au HTML du tableau récapitulatif global.

`PageRecherche.calculSommePage(ClassMAPTable[], String[])` centralise l'appel à
`AdminGen.calculSommeDouble` et signale explicitement un résultat nul.

`FormulaireSommePage.makeRecapSommePage()` :

1. Active les colonnes métier uniquement pour les quatre classes de lignes
   configurées.
2. Affiche les totaux initiaux calculés par `PageRecherche.calculSommePage`.
3. Recalcule les sommes en direct lors de la saisie et des actions sur les
   lignes du tableau multiple.

## Compilation

```bat
ant -f build-apj-core-page.xml patch-page-recherche
```

Cette commande exécute la cible `patch-page-recherche` du fichier
`build-apj-core-page.xml`. Comme cette cible dépend de `compile`, ANT exécute
automatiquement les étapes suivantes :

1. `clean`
2. `compile`
3. `patch-page-recherche`

Les sources Java utilisées sont déjà présentes dans `classe_cree/apj-core`.
Cette cible ANT ne lance pas de décompilation ; elle compile les sources
décompilées puis met à jour le JAR.

### Commande ANT utilisée pour mettre à jour le JAR

```bat
ant -f build-apj-core-page.xml patch-page-recherche
```

Cette commande a été utilisée pour compiler les classes communes et intégrer
leurs fichiers `.class` dans les deux copies locales de `apj-core.jar`. Elle ne
déploie pas l'application sur un serveur.

### Commandes utilisées

```bat
ant -f build-apj-core-page.xml clean
```

- Supprime le dossier temporaire `build-file/build-apj-core`.
- Garantit que les classes ciblées sont recompilées depuis les sources actuelles
  et qu'aucun ancien fichier temporaire ne reste.

```bat
ant -f build-apj-core-page.xml compile
```

- Exécute d'abord `clean`.
- Compile uniquement les six classes ciblées :
  `PageRecherche.java`, `PageRechercheGroupe.java`,
  `PageRechercheMultiple.java`, `PageRechercheChoix.java`,
  `PageUpdateMultiple.java` et `FormulaireSommePage.java`.
- Produit `build-file/build-apj-core/affichage/PageRecherche.class`.
- Produit également les cinq autres classes `.class` ciblées.
- Utilise Java 8 (`source="1.8"` et `target="1.8"`).
- Utilise `build-file/lib/*.jar` et
  `build-file/ear/socobis-ejb.jar` comme classpath.

```bat
ant -f build-apj-core-page.xml patch-page-recherche
```

- Exécute `clean`, puis `compile`.
- Met à jour `build-file/lib/apj-core.jar` avec
  les six classes compilées listées ci-dessus.
- Copie ce JAR vers
  `build-file/socobis_war/WEB-INF/lib/apj-core.jar`.
- Cette commande est la commande normale à relancer après une modification
  d'une des classes ciblées.

### Vérification du JAR

```bat
javap -classpath build-file\lib\apj-core.jar -p affichage.PageRecherche
```

- Vérifie que les nouvelles méthodes sont présentes dans le JAR :
  `makeTableauRecapPage`, `setEnteteRecapPage` et
  `getEnteteRecapPage`, `calculSommePage`, `ajouterRecapSommePage`.

```bat
javap -verbose -classpath build-file\lib\apj-core.jar affichage.PageRecherche
```

- Vérifie la version binaire du fichier compilé.
- Le résultat attendu est `major version: 52`, correspondant à Java 8.

```bat
ant -f build-apj-core-page.xml clean
```

- Nettoie le dossier temporaire après la compilation et la mise à jour du JAR.

## Validation

- Compilation ANT réussie avec Java 8.
- Le JAR contient les six classes communes compilées par ANT.
- `PageRecherche.class` contient `makeTableauRecapPage`,
  `setEnteteRecapPage`, `getEnteteRecapPage`, `calculSommePage` et
  `ajouterRecapSommePage`.
- `PageUpdateMultiple` instancie `FormulaireSommePage` pour le tableau des lignes.
- Les six classes compilées ont la version binaire `52` (Java 8).
- Les JAR `build-file/lib/apj-core.jar` et
  `build-file/socobis_war/WEB-INF/lib/apj-core.jar` sont synchronisés.
- Aucun déploiement sur le serveur `localhost:8080` n'a été effectué ou vérifié.
