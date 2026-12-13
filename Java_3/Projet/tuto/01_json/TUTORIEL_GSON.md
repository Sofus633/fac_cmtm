# Tutoriel — Charger un niveau JSON avec Gson

## Objectifs

Dans ce tutoriel, vous allez charger en Java un fichier JSON décrivant un niveau, utiliser les informations obtenues et vérifier quelques propriétés du niveau. Nous utiliserons la bibliothèque **Gson** et la méthode `fromJson`.

L'exemple reprend le format du projet Robot de livraison. Il ne fournit ni le moteur de jeu ni le solveur : il montre comment récupérer les données à partir desquelles vous pourrez construire votre modèle.

## 1. Préparer le dossier

Il vous faut un **JDK 21 ou supérieur**, un terminal et la bibliothèque Gson. Les commandes ci-dessous sont destinées à Ubuntu.

Vérifiez votre installation Java :

```bash
java -version
javac -version
```

Utilisez le fichier Gson fourni en cours ou téléchargez [Gson 2.10.1](https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar). Placez une copie de ce fichier dans le dossier `lib/`, sous le nom `gson.jar`. L'archive du tutoriel ne contient pas la bibliothèque.

L'organisation attendue est :

```text
tuto_gson_simplifie/
├── lib/
│   └── gson.jar
├── levels/
│   └── 01_premiere_livraison.json
├── src/
│   ├── NiveauData.java
│   ├── ChargeurNiveau.java
│   └── Main.java
├── corrige/
└── TUTORIEL_GSON.md
```

Dans VS Code, ouvrez le dossier `tuto_gson_simplifie`, puis un terminal dans ce dossier. Vous pouvez ajouter `lib/gson.jar` aux **Referenced Libraries** du projet Java si l'éditeur ne reconnaît pas les imports. Les commandes de compilation ci-dessous permettent aussi de vérifier que le JAR est bien trouvé.

## 2. Observer le fichier JSON

Ouvrez `levels/01_premiere_livraison.json` :

```json
{
  "nom": "Première livraison",
  "energieMax": 6,
  "grille": [
    "######",
    "#RPD.#",
    "######"
  ]
}
```

Ce fichier contient un objet avec trois propriétés :

- `nom` : le nom du niveau ;
- `energieMax` : l'énergie initiale et maximale du robot ;
- `grille` : un tableau de chaînes, une chaîne par ligne.

Dans cet exemple, le robot `R` est sur la ligne 1, colonne 1, en commençant la numérotation à zéro.

## 3. Définir une représentation Java

Le fichier `NiveauData.java` contient :

```java
import java.util.List;

public record NiveauData(
    String nom,
    Integer energieMax,
    List<String> grille
) { }
```

Les noms des composantes correspondent aux noms des propriétés du JSON. Gson pourra ainsi les associer lors de la lecture. `Integer` représente ici un entier et peut aussi valoir `null` : cela permet de repérer un champ `energieMax` absent ou nul.

Ce record représente les **données lues dans le fichier**. Ce n'est pas encore le modèle du jeu : il faudra ensuite transformer les lignes et leurs caractères en cases, robot et objets adaptés à votre conception.

## 4. Lire le fichier avec Gson

Voici le principe utilisé dans `ChargeurNiveau.java` :

```java
try (var lecteur = Files.newBufferedReader(chemin, StandardCharsets.UTF_8)) {
    var niveau = new Gson().fromJson(lecteur, NiveauData.class);
    // Utiliser niveau...
}
```

- `chemin` est un `Path` indiquant où se trouve le fichier.
- `newBufferedReader` ouvre le fichier en UTF-8.
- `fromJson` lit les données JSON et crée un objet `NiveauData`.
- Le `try` avec ressources ferme le lecteur à la fin du bloc, même en cas d'erreur.

Les imports correspondants sont :

```java
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
```

Ouvrez le fichier complet `src/ChargeurNiveau.java`. La méthode `charger` lit le fichier, vérifie les données puis renvoie le niveau obtenu. Le fichier `Main.java` lui transmet le chemin donné au lancement.

## 5. Vérifier les données obtenues

La lecture d'un fichier ne garantit pas que le niveau décrit est utilisable. Par exemple, un champ peut être absent, l'énergie peut être négative ou les lignes de la grille peuvent avoir des longueurs différentes.

Dans la méthode `verifier`, nous contrôlons notamment :

```java
if (niveau.nom() == null || niveau.nom().isBlank()) {
    throw new IllegalArgumentException("Le nom du niveau est manquant.");
}
if (niveau.energieMax() == null || niveau.energieMax() <= 0) {
    throw new IllegalArgumentException("L'energie maximale doit etre positive.");
}
```

Le code fourni vérifie aussi que la grille est présente, non vide et rectangulaire. Lorsque l'une de ces conditions échoue, le chargeur signale une erreur. `Main` affiche le message sur la sortie d'erreur et termine le programme.

**Pour le projet**, ces premiers contrôles devront être complétés : symboles autorisés, exactement un robot, au moins un colis et une zone de livraison, et autres contraintes du contrat. La conversion directe avec Gson peut accepter certaines conversions de type : ces seules vérifications ne constituent donc pas une validation stricte de tous les types JSON. Le niveau valide fourni convient à ce tutoriel ; pour les données invalides, votre projet devra respecter le contrat annoncé.

## 6. Compiler l'exemple

Dans un terminal ouvert à la racine de `tuto_gson_simplifie` :

```bash
mkdir -p build/classes
javac -encoding UTF-8 -cp lib/gson.jar -d build/classes src/*.java
```

- `-cp lib/gson.jar` indique au compilateur où trouver Gson.
- `-d build/classes` indique où écrire les fichiers `.class`.
- `src/*.java` désigne les fichiers sources de l'exemple.

Cette commande ne modifie pas vos fichiers `.java`.

## 7. Exécuter l'exemple

```bash
java -cp build/classes:lib/gson.jar Main levels/01_premiere_livraison.json
```

Le chemin de classes donné après `-cp` contient les classes compilées **et** Gson, séparés par `:` sous Ubuntu. `Main` est la classe à lancer ; le chemin après `Main` devient le premier argument du programme, accessible dans `args[0]`.

Résultat attendu :

```text
Nom : Première livraison
Energie maximale : 6
Grille :
######
#RPD.#
######
```

Testez aussi un chemin inexistant :

```bash
java -cp build/classes:lib/gson.jar Main levels/inexistant.json
```

Le programme affiche une erreur : le chemin est interprété à partir du dossier courant du terminal.

## 8. À vous de jouer

1. **Dimensions.** Modifiez `Main` pour afficher le nombre de lignes et de colonnes après le chargement. Avec le niveau fourni, vous devez obtenir 3 lignes et 6 colonnes.
2. **Position du robot.** Parcourez les lignes de `niveau.grille()` et affichez les coordonnées du caractère `R`. Avec ce niveau, le résultat attendu est ligne 1, colonne 1.
3. **Grille incorrecte.** Créez une copie personnelle du fichier JSON, raccourcissez une ligne puis lancez le programme avec cette copie. Observez le message d'erreur. Ne modifiez pas le niveau commun d'origine.
4. **Énergie incorrecte.** Dans une autre copie personnelle, donnez à `energieMax` la valeur 0, puis testez le programme.
5. **Vers le modèle du projet.** Réfléchissez à la conversion de chaque caractère vers un objet du jeu. Où placeriez-vous cette conversion pour que les méthodes de déplacement n'aient pas à comparer des caractères ?

Des éléments de correction sont proposés dans `corrige/CORRIGE.md`.

## 9. Difficultés fréquentes

- `package com.google.gson does not exist` : vérifiez que le fichier s'appelle `lib/gson.jar` et que `-cp lib/gson.jar` figure dans la commande `javac`.
- `NoClassDefFoundError` concernant Gson : vérifiez que `lib/gson.jar` figure aussi dans le chemin de classes de la commande `java`.
- Fichier JSON introuvable : vérifiez votre dossier courant avec `pwd`, puis le chemin passé après `Main`.
- Les imports sont soulignés dans VS Code : vérifiez les *Referenced Libraries* du projet et l'emplacement du JAR.

La création d'un JAR exécutable autonome et les options de lancement sont abordées dans un tutoriel séparé.
