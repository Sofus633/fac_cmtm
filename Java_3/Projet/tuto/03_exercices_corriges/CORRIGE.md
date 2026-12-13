# Corrigé indicatif des exercices

Les exercices prolongent les deux exemples fournis. Il existe d'autres solutions correctes. Les extraits sont à insérer dans les classes mentionnées : ils ne constituent pas une solution du projet.

## Tutoriel 1 — JSON

### 1. Dimensions de la grille

Après le chargement, dans le `try` de `Main` :

```java
System.out.println("Lignes : " + niveau.grille().size());
System.out.println("Colonnes : " + niveau.grille().get(0).length());
```

Le chargeur vérifie que la grille n'est pas vide et que ses lignes ont la même longueur. Pour le niveau fourni : 3 lignes et 6 colonnes.

### 2. Chercher le robot

Cette méthode peut être ajoutée dans `Main` :

```java
private static void afficherRobot(NiveauData niveau) {
    for (int ligne = 0; ligne < niveau.grille().size(); ligne++) {
        String contenu = niveau.grille().get(ligne);
        for (int colonne = 0; colonne < contenu.length(); colonne++) {
            if (contenu.charAt(colonne) == 'R') {
                System.out.println("Robot : ligne " + ligne + ", colonne " + colonne);
                return;
            }
        }
    }
}
```

Dans `main`, après le chargement : `afficherRobot(niveau);`. Le chargeur garantit ici qu'il existe exactement un robot. Ce parcours concerne la donnée du fichier ; le modèle du jeu doit ensuite disposer d'une position et d'objets typés.

### 3 et 4. Essais invalides

Copiez le fichier puis, dans la copie, remplacez la dernière ligne `######` par `#####`. Le programme renvoie un code non nul et signale que la grille doit être rectangulaire. Avec un caractère `?` dans une ligne, il indique un symbole inconnu. Avec aucun `R`, il indique que les éléments requis manquent. Le fichier commun d'origine reste inchangé.

### 5. Données et modèle

Une classe dédiée à la construction du modèle peut parcourir les lignes et appeler `fabriqueCase(symbole)` pour créer des cases ; les symboles correspondant au robot et aux objets sont également convertis en objets et positions. Cette conversion intervient après lecture et validation. Le code du déplacement invoque ensuite les opérations des cases, sans comparer des caractères. Le choix détaillé des classes appartient au projet.

## Tutoriel 2 — Options et JAR

### 1. Ajouter `--nom`

Dans la condition de validation du `main`, autorisez aussi `--nom` :

```java
if (args.length != 2 || (!args[1].equals("--info")
        && !args[1].equals("--json") && !args[1].equals("--nom"))) {
    System.err.println("Utilisation : java -jar demo.jar niveau.json --info|--json|--nom");
    System.exit(2);
}
```

Ajoutez dans le `switch` :

```java
case "--nom" -> System.out.println(niveau.nom());
```

Relancez `bash construire.sh` après modification puis `java -jar demo.jar levels/01_premiere_livraison.json --nom`. Attention au court-circuit : `args[1]` n'est consulté que si `args.length == 2`.

### 2. Lancer depuis un autre dossier

Depuis la racine du tutoriel :

```bash
PROJET_TUTO="$(pwd)"
cd /tmp
java -jar "$PROJET_TUTO/demo.jar" "$PROJET_TUTO/levels/01_premiere_livraison.json" --info
```

Le résultat doit être identique, car les deux chemins sont absolus. Il faut ensuite revenir dans le dossier de travail pour les commandes suivantes.

### 3. Ajouter l'énergie au résumé JSON

Modifiez le record et sa construction dans `Main` :

```java
private record Resume(String nom, int lignes, int colonnes, int energieMax) { }
```

```java
var resume = new Resume(niveau.nom(), niveau.grille().size(),
        niveau.grille().get(0).length(), niveau.energieMax());
```

Reconstruisez le JAR puis lancez l'option `--json`. Le résultat inclut `"energieMax":6` : la valeur JSON est un nombre, pas une chaîne.

### 4. Redirection et code de retour

```bash
java -jar demo.jar levels/01_premiere_livraison.json --inconnue 2> erreur.txt
code=$?
cat erreur.txt
printf 'Code : %s\n' "$code"
```

Il faut enregistrer le code immédiatement après le lancement : une commande telle que `cat` modifie à son tour `$?`. Ici l'option est invalide et le code vaut 2. Les erreurs de chargement donnent le code 1.

### 5. Rôle des arguments

`-jar` est interprété par la commande `java`. Le chemin du niveau et `--info` ou `--json` sont transmis à `Main.main` dans `args`. Les modes de cet exemple ne simulent pas de partie ; pour le projet, les étudiants doivent implémenter le contrat complet `--test` et `--solve`.
