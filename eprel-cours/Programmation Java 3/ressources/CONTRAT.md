# Contrat commun de lancement

Ce document complète le sujet. Il définit les échanges avec le programme, sans imposer les noms de vos classes internes. Le JAR `robot.jar` est autonome et exécutable avec Java 21 ; les niveaux sont des fichiers externes en UTF-8.

## Les trois modes

```bash
java -jar robot.jar levels/01_premiere_livraison.json
java -jar robot.jar levels/01_premiere_livraison.json --test
java -jar robot.jar levels/01_premiere_livraison.json --solve
```

Le premier mode permet de jouer au clavier ; documentez vos commandes dans le README. Dans les deux autres modes, la sortie standard contient **un seul objet JSON** et aucun autre texte ; les diagnostics éventuels vont sur la sortie d'erreur. Le programme termine avec le code de sortie 0 en cas de résultat normal. Une erreur (fichier inexistant, JSON ou niveau invalide, commande invalide) est signalée sur la sortie d'erreur avec un code de sortie non nul. Le JAR ne doit pas modifier le fichier de niveau.

## Mode `--test`

L'entrée standard contient un seul objet JSON avec une liste d'actions :

```json
{"actions":["DROITE","RAMASSER","DROITE","DEPOSER"]}
```

Les chaînes autorisées sont exactement `HAUT`, `BAS`, `GAUCHE`, `DROITE`, `RAMASSER`, `DEPOSER`, `OUVRIR_HAUT`, `OUVRIR_BAS`, `OUVRIR_GAUCHE`, `OUVRIR_DROITE`. Chaque action est appliquée dans l'ordre ; une action impossible est sans effet et sans coût. Une chaîne inconnue ou une entrée incorrecte est une erreur. Une liste vide permet d'observer l'état initial. La fin de l'entrée standard termine le JSON ; le programme répond ensuite et s'arrête.

Pour `01_premiere_livraison.json` et la liste d'actions ci-dessus, la réponse attendue est :

```json
{
  "position": [1, 3],
  "energie": 4,
  "colisPorte": false,
  "colisAuSol": [],
  "colisLivres": 1,
  "cles": 0,
  "clesAuSol": [],
  "portesOuvertes": [],
  "gagne": true
}
```

Tous les champs sont obligatoires, même si une liste est vide. `position` et chaque position dans les listes sont des paires d'entiers `[ligne, colonne]` ; les indices commencent à 0. `colisAuSol` et `clesAuSol` représentent les objets non ramassés. `portesOuvertes` donne les positions des portes initialement fermées qui ont été ouvertes. L'ordre des positions dans les listes n'a pas d'importance ; chaque position apparaît au plus une fois. `colisLivres` est un entier, `cles` le nombre de clés détenues et `colisPorte` et `gagne` des booléens JSON.

Par exemple, après compilation du JAR :

```bash
printf '%s\n' '{"actions":["DROITE","RAMASSER","DROITE","DEPOSER"]}' | java -jar robot.jar levels/01_premiere_livraison.json --test
```

## Mode `--solve`

Le programme cherche depuis l'état initial du niveau fourni. Les actions ont le même nom et les mêmes règles qu'en mode `--test`. La première solution produite par la recherche en largeur doit minimiser le **nombre d'actions**, chaque action réussie comptant pour une étape. Une action sans effet n'est pas nécessaire dans une solution minimale.

Exemple de résultat normal :

```json
{"statut":"solution","actions":["DROITE","RAMASSER","DROITE","DEPOSER"],"etatsExplores":5}
```

Le nombre d'états montrés dans l'exemple est illustratif. `etatsExplores` est le nombre d'états distincts retirés de la file pendant la recherche, état gagnant inclus. Il est donc au moins égal à 1. Une autre suite de longueur minimale est acceptée si elle résout le niveau.

Après épuisement complet des états atteignables sans victoire :

```json
{"statut":"aucune_solution","actions":[],"etatsExplores":5}
```

Si la recherche est interrompue à cause d'une limite de ressources avant sa conclusion :

```json
{"statut":"limite","actions":[],"etatsExplores":1000}
```

La valeur `limite` ne signifie pas que le niveau est insoluble. Les limites éventuelles doivent figurer dans le README. La recherche doit fonctionner sur les niveaux communs ; le rejeu interactif de la solution est également demandé dans le sujet.

## Format des niveaux

Les fichiers utilisent `nom` (chaîne non vide), `energieMax` (entier strictement positif) et `grille` (liste non vide de chaînes de même longueur non nulle). Les symboles sont ceux du sujet. Un niveau contient exactement un `R`, au moins un `P` et au moins un `D`. Les caractères inconnus et les champs requis absents ou de mauvais type rendent le niveau invalide. Une grille valide peut être insoluble. Tous les niveaux fournis respectent ce format. Un mur d'enceinte n'est pas obligatoire : sortir de la grille est interdit.
