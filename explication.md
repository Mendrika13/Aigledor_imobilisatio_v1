# Explication de la modification

## Objectif

La liste des factures affiche jusqu'a 100 lignes par page. Le recapitulatif existant presente les totaux de toute la periode filtree, meme lorsque le nombre total de factures depasse les lignes visibles.

Un deuxieme recapitulatif, intitule **Recapitulation de la page**, est maintenant affiche juste sous le recapitulatif global et avant la liste des factures. Il indique le nombre de factures affichees sur la page ainsi que les six sommes deja presentes dans le recapitulatif global :

- montant TTC ;
- montant paye ;
- montant restant ;
- montant TTC en Ar ;
- montant paye en Ar ;
- montant restant en Ar.

## Fonctionnement

1. La page conserve son fonctionnement et son recapitulatif global existants.
2. Apres la creation du tableau, le code lit les objets deja transmis a ce tableau avec `pr.getTableau().getData()`. Ces objets correspondent aux lignes effectivement affichees sur la page courante.
3. Pour chaque objet, il additionne les six champs de montant deja utilises par le recapitulatif global (`colSomme`). Aucune nouvelle recherche ni aucun recalcul depuis la base de donnees n'est effectue.
4. Les sommes sont formatees avec `Utilitaire.formaterAr`, comme le recapitulatif existant.
5. Le nouveau tableau est affiche entre le recapitulatif global et la liste des factures. Si la page contient moins de 100 lignes, le calcul porte uniquement sur les lignes presentes.

## Fichiers modifies ou ajoutes

- `socobis-war/web/pages/vente/vente-liste.jsp` — ajout du calcul des sommes a partir des objets deja charges pour la page courante et affichage du nouveau recapitulatif.
- `explication.md` — presente cette modification, son fonctionnement et la liste des fichiers touches.

La copie situee dans `build-file/socobis_war` n'a pas ete modifiee : elle est generee a partir des sources Web lors de la construction du WAR.
