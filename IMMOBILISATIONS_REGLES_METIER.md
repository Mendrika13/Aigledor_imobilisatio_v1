# Module Immobilisations : règles métier

## 1. Calcul linéaire

| Grandeur | Formule |
|---|---|
| Base amortissable | valeur d'acquisition − valeur résiduelle |
| Taux annuel | 100 / durée |
| Dotation d'une période | base restante × jours de la période / jours restants |
| Cumul | somme des dotations jusqu'à la période |
| VNC | valeur d'acquisition − cumul |

À la création, la base restante est la base entière et les jours restants valent durée × 360. Après des validations, seuls le reste de la base et le reste des jours sont répartis.

**Arrondi** : chaque montant est arrondi à 2 décimales par `Utilitaire.arrondir`. La dernière dotation reçoit l'écart, si bien que le cumul final égale toujours la base. Exemple : 10 000 000 sur 3 ans donne 3 333 333,33 puis 3 333 333,33 puis 3 333 333,34.

Tous les montants sont en ariary.

## 2. Prorata temporis

- L'amortissement commence à la **date de mise en service**.
- Une année compte 360 jours et un mois 30 jours.
- L'exercice N commence le 1er du mois `mois_debut` de la table `compta_exercice` pour l'année N. Si l'année n'y figure pas, le dernier exercice antérieur connu s'applique ; à défaut, le premier connu, ou janvier si la table est vide.
- L'exercice peut donc commencer n'importe quel **mois**. La table ne contient pas de jour de début : un exercice commençant en cours de mois n'est pas géré.
- Un plan qui commence en cours d'exercice s'étend sur un exercice de plus.

Exemple : 6 000 000 sur 3 ans, mise en service le 01/07/2026, exercice civil.

| Exercice | Jours | Dotation | Cumul | VNC |
|---|---|---|---|---|
| 2026 | 180 | 1 000 000 | 1 000 000 | 5 000 000 |
| 2027 | 360 | 2 000 000 | 3 000 000 | 3 000 000 |
| 2028 | 360 | 2 000 000 | 5 000 000 | 1 000 000 |
| 2029 | 180 | 1 000 000 | 6 000 000 | 0 |

Si l'exercice commence en juillet, un bien mis en service le 01/10/2026 pour un an est amorti 270 jours sur l'exercice 2026 et 90 jours sur 2027.

## 3. Contrôles de saisie

- Désignation, date d'acquisition et date de mise en service obligatoires.
- Mise en service égale ou postérieure à l'acquisition.
- Valeur d'acquisition supérieure à 0.
- Valeur résiduelle entre 0 et la valeur d'acquisition.
- Durée entière de 1 à 100 ans.
- Code unique sans distinction de casse ; s'il est vide, il prend l'identifiant.
- Catégories proposées : comptes commençant par 20 ou par 212 à 218. Les terrains (211) et les immobilisations en cours ne sont pas proposés.

## 4. Validation des dotations

- La validation se fait par exercice, dans l'ordre chronologique. Plusieurs exercices peuvent être validés ensemble pour un rattrapage.
- Une dotation ne peut être validée qu'une fois. Un index unique en base l'impose aussi.
- Un exercice dont la date de début est future est refusé.
- La validation d'un exercice clôturé est autorisée, pour permettre la reprise d'anciens biens.
- Seule la dernière dotation validée peut être annulée, et uniquement si l'exercice n'est pas clôturé.
- Aucune écriture comptable n'est créée.

## 5. Modification

| Donnée modifiée | Motif | Effet sur le plan |
|---|---|---|
| Code, désignation, catégorie, description, date d'acquisition | Facultatif | Aucun |
| Valeur, valeur résiduelle, durée | Obligatoire | Périodes validées conservées, suite recalculée |
| Date de mise en service | Obligatoire | Recalcul ; refusée dès qu'une période est validée |

Sont refusées après validation : une base inférieure au cumul validé, et une durée déjà consommée par les périodes validées alors qu'il reste un montant à amortir.

Les prévisions remplacées restent en base avec l'état 0. Chaque changement réel crée une ligne d'historique avec la date, l'heure, l'utilisateur, le motif et les valeurs avant et après.

Exemple : 6 000 000 sur 3 ans avec 2024 validé (2 000 000), durée portée à 5 ans. Les quatre exercices suivants reçoivent chacun 1 000 000.

## 6. Suppression

- Immobilisation : refusée si une dotation est validée ou si le bien est regroupé. Sinon, ses prévisions sont supprimées avec elle et son historique est conservé.
- Dotation et historique : jamais supprimés directement.

## 7. Immobilisations composées

- Un regroupement contient au moins deux immobilisations existantes.
- Une immobilisation appartient à un seul regroupement.
- Le plan global est une **somme calculée à la lecture** : aucune dotation supplémentaire n'est enregistrée.
- Chaque composant garde sa durée. La durée affichée du groupe est la plus longue durée de ses composants. Si les mises en service diffèrent, le plan couvre toutes les années concernées.
- La validation se fait sur chaque bien, pas sur le groupe.
- La dissolution conserve les biens et leurs plans.

Exemple : A (6 000 000 sur 3 ans) et B (10 000 000 sur 5 ans), mis en service le 01/01/2024.

| Année | A | B | Global | Cumul | VNC |
|---|---|---|---|---|---|
| 2024 | 2 000 000 | 2 000 000 | 4 000 000 | 4 000 000 | 12 000 000 |
| 2025 | 2 000 000 | 2 000 000 | 4 000 000 | 8 000 000 | 8 000 000 |
| 2026 | 2 000 000 | 2 000 000 | 4 000 000 | 12 000 000 | 4 000 000 |
| 2027 | 0 | 2 000 000 | 2 000 000 | 14 000 000 | 2 000 000 |
| 2028 | 0 | 2 000 000 | 2 000 000 | 16 000 000 | 0 |
