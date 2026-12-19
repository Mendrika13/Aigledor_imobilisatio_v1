# Sommes de page en EUR

## Règle appliquée

Le récapitulatif paginé convertit les colonnes monétaires configurées en EUR.
Pour chaque devise de ligne, il utilise le taux le plus récent dont `daty` est
inférieur ou égal à `CURRENT_DATE` dans `tauxdechange`.

- `AR` / `MGA` : montant en EUR = montant en Ariary / taux EUR.
- `EUR` : le montant est déjà en EUR.
- Toute autre devise, par exemple `USD` : montant en EUR =
  montant × taux de la devise / taux EUR.
- Les colonnes explicitement exprimées en Ariary (`...Ar`, `...Ariary`,
  `...MGA`) sont toujours traitées comme des montants AR, quelle que soit la
  devise de la ligne.
- Une ligne sans champ `idDevise` ou sans valeur de devise est traitée comme AR,
  conformément à la devise par défaut du projet.
- Les quantités, heures, poids, nombres et colonnes de stock ne sont pas
  convertis.
- La classification des colonnes configurées est basée sur leur nom : les
  familles `montant`, `credit`, `debit`, `budget`, `frais`, `salaire`,
  `paiement`, etc. sont monétaires ; `qte`, `heure`, `poids`, `entree`, `sortie`,
  `ecart` et les compteurs restent non monétaires.
- Si aucun taux EUR valide n'existe, les cellules de sommes monétaires restent
  vides ; aucune valeur de remplacement `1` n'est utilisée.
- Le titre du tableau indique « Somme de la page (EUR) ». Les libellés existants
  des colonnes sont conservés.

Les règles de dernière page restent inchangées : la somme de page n'est affichée
que sur une page complète qui n'est pas la dernière.

## Fichiers modifiés

- `classe_cree/apj-core/affichage/PageRecherche.java`
  - Convertit chaque somme monétaire selon la devise de chaque ligne.
  - Recherche les taux avec la contrainte `daty <= CURRENT_DATE`, puis utilise
    le taux daté le plus récent.
  - Reconnaît les colonnes monétaires configurées et laisse les quantités,
    heures, poids et valeurs de stock inchangés.
  - Masque une somme convertie si son taux EUR ou son taux source est absent,
    nul ou invalide.
- `SommePageAll.md`
  - Ajout d'un renvoi vers ce guide et d'une note sur la conversion des sommes
    monétaires.
- `devise.md`
  - Nouveau guide des règles, fichiers concernés et tests manuels.
- `build-file/lib/apj-core.jar` et
  `build-file/socobis_war/WEB-INF/lib/apj-core.jar`
  - JAR mis à jour par la cible ANT ; ils contiennent la classe commune compilée.

`PageRechercheGroupe.java`, `PageRechercheMultiple.java` et
`PageRechercheChoix.java` ne sont pas modifiés pour cette évolution : ils
appellent déjà la méthode commune de `PageRecherche`. Les JSP de liste ne sont
pas modifiés individuellement. `build-apj-core-page.xml` a été utilisé tel quel
et n'a pas été modifié.

Exemples de JSP à utiliser pour tester :

- `socobis-war/web/pages/vente/vente-liste.jsp` : somme à la fois des montants
  de la devise de la ligne et des colonnes Ariary.
- `socobis-war/web/pages/facturefournisseur/facturefournisseur-liste.jsp` :
  somme de colonnes explicitement en Ariary.

Le formulaire interactif `FormulaireSommePage` n'est pas concerné par cette
conversion ; il ne s'agit pas d'une somme de liste paginée.

## Taux observés dans la base locale

La configuration du projet pointe vers la base PostgreSQL `aigledor`. Lors de la
vérification, les taux les plus récents antérieurs ou égaux à la date courante
étaient :

| Devise | Date du taux | Taux |
|---|---:|---:|
| AR | 2025-03-24 | 1.00 |
| EUR | 2025-05-14 | 16.00 |
| USD | 2025-04-19 | 70000.00 |

Ces valeurs sont un instantané de la base locale ; vérifier qu'elles sont
attendues avant un essai métier. La requête de sélection est :

```sql
SELECT DISTINCT ON (iddevise) iddevise, daty, taux
FROM tauxdechange
WHERE daty <= CURRENT_DATE
ORDER BY iddevise, daty DESC;
```

Pour contrôler uniquement le taux EUR :

```sql
SELECT iddevise, daty, taux
FROM tauxdechange
WHERE iddevise = 'EUR'
  AND daty <= CURRENT_DATE
ORDER BY daty DESC
LIMIT 1;
```

Connexion locale (le mot de passe est demandé par `psql`) :

```bat
psql -U postgres -h localhost -d aigledor
```

## Guide de test manuel

1. Vérifier les taux avec les requêtes ci-dessus. La ligne retenue doit être la
   plus récente avec `daty <= CURRENT_DATE` ; une ligne future ne doit pas être
   prise en compte.
2. Compiler et mettre à jour les JAR locaux :

   ```bat
   ant -f build-apj-core-page.xml patch-page-recherche
   ```

   Cette cible compile les classes communes et copie `apj-core.jar` dans les
   deux emplacements locaux configurés par le fichier ANT.
3. Redéployer ou redémarrer l'application pour qu'elle charge le JAR mis à jour.
   Une simple mise à jour du JAR sur disque ne remplace pas nécessairement la
   classe déjà chargée par le serveur.
4. Ouvrir une liste paginée avec suffisamment de données pour avoir au moins
   deux pages. Par exemple :

   ```text
   http://localhost:8080/aigledor/pages/module.jsp?but=vente/vente-liste.jsp
   http://localhost:8080/aigledor/pages/module.jsp?but=facturefournisseur/facturefournisseur-liste.jsp
   ```

   Pour respecter la règle existante, tester la première page complète, avec une
   page suivante disponible. La somme de page est masquée sur une page incomplète
   ou la dernière.
5. Tester la liste de vente avec des lignes en AR, EUR et USD :
   - les montants dont le nom finit par `Ar` sont interprétés comme MGA ;
   - les autres montants monétaires suivent `idDevise` sur chaque ligne ;
   - comparer les valeurs affichées à la formule indiquée dans « Règle
     appliquée ».
6. Tester `facturefournisseur/facturefournisseur-liste.jsp` : les colonnes
   `montantttcAr`, `montantpayeAr` et `montantresteAr` doivent être divisées par
   le taux EUR retenu.
7. Vérifier une liste qui somme une quantité, par exemple `qte` : sa somme doit
   rester inchangée et ne pas être convertie.
8. Dans une base de test uniquement, vérifier le cas sans taux valide : les
   montants convertis doivent rester vides et ne doivent pas être affichés comme
   si le taux valait `1`. Ne pas supprimer de taux sur la base de production.

Avec les valeurs observées lors de la vérification, un test arithmétique simple
est `1 600 MGA / 16.00 = 100 EUR`. Pour une ligne USD, la conversion attendue
est `montantUSD × 70000.00 / 16.00` ; contrôler d'abord que ces taux de test
sont bien ceux attendus par l'application.

## Validation réalisée

- `ant -f build-apj-core-page.xml patch-page-recherche` : réussi.
- Les six classes ciblées par la cible ANT ont été compilées en bytecode Java 8.
- L'application n'a pas été ouverte dans un navigateur pendant cette
  modification ; le test visuel reste à effectuer après déploiement.
