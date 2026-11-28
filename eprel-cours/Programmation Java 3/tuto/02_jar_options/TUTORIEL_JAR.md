# Tutoriel 2 — Options et JAR exécutable autonome

## Objectifs

Dans ce tutoriel, vous allez transmettre des arguments à un programme Java, produire un JAR exécutable et y inclure Gson. Le petit programme charge un niveau du projet et propose `--info` ou `--json`.

**Attention :** les options `--info` et `--json` sont propres à cet exemple pédagogique. Elles ne réalisent pas les modes `--test` et `--solve` demandés dans le contrat du projet. Elles montrent les techniques nécessaires pour les construire vous-mêmes.

## 1. Préparer le dossier

Utilisez le même JDK que pour le tutoriel JSON. Placez une copie de Gson dans `02_jar_options/lib/gson.jar`. Le fichier n'est pas inclus dans l'archive. Ouvrez un terminal dans le dossier `02_jar_options` et vérifiez :

```bash
java -version
javac -version
jar --version
ls lib/gson.jar levels/01_premiere_livraison.json
```

L'exemple réutilise le même chargeur que le tutoriel 1. Lisez `src/Main.java` avant de poursuivre.

## 2. Comprendre les arguments

La méthode principale reçoit les arguments dans `String[] args` :

```java
public static void main(String[] args) {
    // args[0] : chemin du niveau
    // args[1] : option
}
```

Pour la commande suivante :

```bash
java -jar demo.jar levels/01_premiere_livraison.json --info
```

`args[0]` vaut `levels/01_premiere_livraison.json` et `args[1]` vaut `--info`. Le programme commence par vérifier le nombre d'arguments et la validité de l'option. Le nom `demo.jar`, la commande `java` et `-jar` ne figurent pas dans `args`.

Dans l'exemple, un `switch` sur une chaîne choisit le mode. Dans le projet, cette lecture peut produire une action ou une configuration typée. Le `switch` sur une chaîne des options de lancement **ne remplace pas** le pattern matching sur les actions demandé dans le sujet.

## 3. Compiler les classes

À la racine de `02_jar_options` sous Ubuntu :

```bash
mkdir -p build/classes
javac -encoding UTF-8 -cp lib/gson.jar -d build/classes src/*.java
java -cp build/classes:lib/gson.jar Main levels/01_premiere_livraison.json --info
```

Affichage attendu :

```text
Niveau : Première livraison
Lignes : 3
Colonnes : 6
```

Essayez ensuite `--json` à la place de `--info`. Le programme affiche un objet JSON contenant les champs `nom`, `lignes` et `colonnes` :

```json
{"nom":"Première livraison","lignes":3,"colonnes":6}
```

Cette sortie est créée avec `new Gson().toJson(resume)`. L'ordre des propriétés et les espaces ne sont pas importants pour un lecteur JSON ; les noms, valeurs et types le sont.

## 4. Créer un premier JAR : comprendre la dépendance

```bash
jar --create --file demo-simple.jar --main-class Main -C build/classes .
java -jar demo-simple.jar levels/01_premiere_livraison.json --info
```

Le manifeste contient la classe principale grâce à `--main-class Main`. Toutefois, ce premier JAR ne contient que les classes de votre programme. Avec cet exemple utilisant Gson, vous devriez obtenir une erreur liée à `com.google.gson` si la dépendance n'est pas trouvée : cela montre pourquoi il faut préparer un JAR autonome. Selon l'environnement, un classpath déclaré dans le manifeste pourrait fournir une dépendance externe, mais le contrat du projet demande ici un JAR autonome.

L'option `-cp` de `java` ne permet pas d'ajouter Gson à un lancement utilisant `java -jar` : le classpath utilisateur spécifié ainsi est ignoré dans ce mode. Il faut intégrer Gson au JAR ou utiliser un autre mécanisme de dépendances ; nous utilisons ici la première solution.

## 5. Construire le JAR autonome

Exécutez le script fourni :

```bash
bash construire.sh
java -jar demo.jar levels/01_premiere_livraison.json --info
java -jar demo.jar levels/01_premiere_livraison.json --json
```

Le script :

1. compile les sources dans `build/classes` en utilisant `lib/gson.jar` ;
2. extrait les classes de Gson dans un répertoire de construction ;
3. retire les métadonnées de signature et de module qui ne correspondent plus au nouvel assemblage, ainsi que l'ancien manifeste ;
4. y copie les classes compilées de l'exemple ;
5. construit `demo.jar` avec `Main` comme classe principale.

Il remplace les dossiers de travail `build/classes` et `build/fat` de ce tutoriel : ne les utilisez pas pour conserver votre code source. Le script ne modifie pas `src/` ni `lib/gson.jar`.

**Important :** cette recette convient à cet exemple simple, avec une seule dépendance Gson. Assembler arbitrairement plusieurs bibliothèques peut créer des collisions de fichiers ou nécessiter la fusion de métadonnées ; il faudrait alors adapter la construction.

## 6. Vérifier que le JAR est autonome

Vérifiez qu'il contient à la fois votre classe et Gson :

```bash
jar tf demo.jar | grep -E '(^Main.class$|^com/google/gson/Gson.class$)'
```

Puis lancez-le depuis un autre dossier, avec des chemins **absolus** vers le JAR et le niveau. Par exemple, à partir de `02_jar_options` :

```bash
PROJET_TUTO="$(pwd)"
cd /tmp
java -jar "$PROJET_TUTO/demo.jar" "$PROJET_TUTO/levels/01_premiere_livraison.json" --json
```

Le niveau reste un fichier externe. Le fait de changer de dossier ne doit pas casser le programme si les chemins donnés sont corrects. Revenez ensuite dans le dossier du tutoriel.

## 7. Sortie standard, sortie d'erreur et code de retour

Dans le terminal, essayez :

```bash
java -jar demo.jar levels/01_premiere_livraison.json --json > resultat.json
cat resultat.json
java -jar demo.jar fichier-inexistant.json --info
```

Le premier lancement envoie le JSON de la sortie standard vers `resultat.json`. Une erreur va sur la sortie d'erreur avec un code non nul. Dans un terminal Bash, `echo $?` exécuté juste après la commande affiche son code de retour : `0` pour un succès ; une valeur non nulle pour une erreur.

Dans les modes `--test` et `--solve` du projet, il faudra respecter le contrat : produire exactement le JSON demandé sur la sortie standard, et placer les diagnostics sur la sortie d'erreur. Les données de `--test` sont lues sur l'entrée standard : ce tutoriel n'implémente pas cette partie.

## 8. Lire du JSON sur l'entrée standard

Pour comprendre le principe du mode `--test` du projet, considérez ce petit extrait indépendant :

```java
import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

record Demande(List<String> actions) { }

// Dans une methode :
var lecteur = new InputStreamReader(System.in, StandardCharsets.UTF_8);
Demande demande = new Gson().fromJson(lecteur, Demande.class);
```

Avec une entrée comme `{"actions":["DROITE","RAMASSER"]}`, `demande.actions()` donne accès à la liste des chaînes. Cet extrait est un point de départ : dans le projet, il faut aussi vérifier que l'objet et la liste existent, que chaque action est connue, appliquer les actions au modèle puis écrire **l'état complet** conforme au contrat. Une entrée incorrecte doit produire une erreur sur la sortie d'erreur et un code non nul. Le programme lit le JSON jusqu'à la fin de l'entrée ; dans un terminal, une redirection de fichier ou un tube ferme cette entrée automatiquement.

Par exemple, le contrat du projet prévoit une commande de cette forme :

```bash
printf '%s\n' '{"actions":["DROITE","RAMASSER"]}' | \
  java -jar robot.jar levels/01_premiere_livraison.json --test
```

Ne lancez pas cette commande avec `demo.jar` : son option `--test` n'existe pas.

## 9. Exercices

1. Ajoutez une option `--nom` qui affiche uniquement le nom du niveau. Vérifiez les options connues et inconnues.
2. Depuis `/tmp`, lancez le JAR avec un niveau externe donné par son chemin absolu.
3. Ajoutez au résumé JSON une propriété `energieMax` contenant l'énergie du niveau. Vérifiez sa valeur et son type.
4. Lancez une option inconnue en redirigeant la sortie d'erreur vers `erreur.txt`. Vérifiez que l'erreur y figure et que le programme se termine avec un code non nul.
5. Expliquez la différence entre les arguments du programme et les options de la commande `java`, et entre ce JAR d'exemple et les modes imposés par le projet.

## Difficultés fréquentes

- `no main manifest attribute` : reconstruire le JAR avec `--main-class Main`.
- `Could not find or load main class` : vérifier le nom et le package de la classe principale et la présence des `.class`.
- `NoClassDefFoundError` pour Gson : le JAR autonome n'inclut pas la bibliothèque ; relancer `construire.sh` et inspecter `jar tf demo.jar`.
- `Unable to access jarfile` : vérifier le chemin du JAR depuis le dossier courant.
- Niveau introuvable : vérifier le chemin du fichier externe, indépendamment du chemin du JAR.
