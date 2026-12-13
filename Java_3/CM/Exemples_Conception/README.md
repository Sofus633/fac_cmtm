# Conception logicielle en Java — Exemples du cours

Licence 2 · Programmation JAVA : 3 · UPEC · 2026–2027

Vous allez exécuter le **même parcours sur la même grille** dans cinq versions du jeu. Comparez ensuite les classes qui portent les règles du jeu et celles qui choisissent son affichage.

## Lancer une version dans VS Code

Installez un **JDK 25 ou plus récent** et vérifiez dans le terminal que les deux commandes indiquent une version compatible.

~~~text
java -version
javac -version
~~~

Décompressez l'archive. Dans VS Code, ouvrez **un dossier numéroté**, par exemple `03_switch_rendu`, avec **Fichier → Ouvrir le dossier**. Ouvrez ensuite un terminal intégré à ce dossier et lancez la démo.

~~~text
java Main.java
~~~

Le fichier `Main.java` est le point d'entrée. Il utilise un `main` compact et `IO.print` / `IO.println`. Les autres classes se trouvent dans le même dossier. Si vous ouvrez l'archive entière comme projet Java, VS Code peut signaler des doublons, car chaque version possède ses propres classes `Game`, `Player`, etc. Pour changer de version, ouvrez le dossier correspondant.

Vous pouvez aussi compiler toutes les sources d'une version dans un dossier `out`, puis lancer la classe compilée. Sous Bash ou Zsh, utilisez les commandes suivantes.

~~~bash
javac -d out *.java
java -cp out Main
~~~

Sous PowerShell, utilisez ces commandes.

~~~powershell
javac -d out (Get-ChildItem -Name *.java)
java -cp out Main
~~~

## Ce que vous devez observer

La grille comporte trois colonnes et deux lignes. Les coordonnées commencent à zéro, avec `x` vers la droite et `y` vers le bas. Le joueur commence en haut à gauche avec 10 points d'énergie. Le symbole `@` du joueur recouvre celui de la case occupée.

| Terrain | Symbole ASCII | Effet à chaque entrée |
| --- | :---: | ---: |
| `Plain` | `.` | 0 |
| `Forest` | `F` | −2 |
| `Mountain` | `^` | −3 |
| `PlainWithFood` | `+` | +3 |

La nourriture reste sur la case après le passage. La démo exécute automatiquement les commandes suivantes.

| Commande | Résultat | Position | Énergie |
| --- | --- | --- | ---: |
| Départ | Joueur sur la plaine | (0, 0) | 10 |
| `NORTH` | Refusé, hors de la grille | (0, 0) | 10 |
| `EAST` | Entrée en forêt | (1, 0) | 8 |
| `SOUTH` | Entrée sur la case avec nourriture | (1, 1) | 11 |
| `NORTH` | Retour en forêt | (1, 0) | 9 |
| `EAST` | Entrée en montagne | (2, 0) | 6 |

Commencez par suivre `Game.movePlayer`. Repérez le calcul de la cible, la validation et la mutation du joueur. Le premier déplacement doit laisser la grille affichée et l'énergie identiques au départ.

## Dans quel ordre lire le code ?

| Dossier | Fichiers à ouvrir en priorité | Ce qui change |
| --- | --- | --- |
| `01_naive` | `Game.java`, `Cell.java` | Le moteur calcule l'effet et choisit le caractère par des tests de type. |
| `02_polymorphisme` | `Game.java`, `Cell.java`, `Forest.java` | L'appel `cell.action(player)` applique la règle propre au terrain. Les cellules choisissent aussi leur caractère avec `render()`, ce qui inscrit le rendu ASCII dans le modèle. |
| `03_switch_rendu` | `Cell.java`, `AsciiRenderer.java` | La hiérarchie est scellée et le `switch` exhaustif de la vue choisit le caractère. L'effet reste polymorphe. |
| `04_visiteur` | `CellVisitor.java`, `Forest.java`, `RenderVisitor.java`, `AsciiRenderer.java` | La vue utilise un visiteur qui renvoie un `Character`. La cellule garde sa méthode métier `action`. |
| `05_switch_metier` | `Game.java`, `Cell.java`, `AsciiRenderer.java` | Un `switch` dans le moteur regroupe la table des effets. Un second `switch` dans la vue gère le rendu. |

Les dossiers 1 et 2 reproduisent des étapes du raisonnement du cours. Dans les dossiers 3 à 5, le moteur et les cellules portent les règles, tandis que la vue construit le texte de la grille. `Main.java` joue le rôle de contrôleur de démonstration. Il envoie les commandes et affiche le résultat.

### Suivre le double dispatch

Dans `04_visiteur`, partez de `cell.accept(visitor)` dans `AsciiRenderer` et supposez que la case est une forêt.

1. Le type réel de la cellule fait exécuter `Forest.accept`.
2. Dans cette méthode, le type de `this` fait sélectionner la surcharge `visit(Forest)`.
3. Le type réel du visiteur fait exécuter `RenderVisitor.visit(Forest)`, qui renvoie `'F'`.

Le fichier `ActionVisitor.java` montre une autre opération sur la même hiérarchie. Il retourne un delta d'énergie. La démo utilise `cell.action(player)` pour l'effet métier : vous pouvez lire le visiteur d'action comme une variante à comparer.

## À vous de jouer

1. Dans `03_switch_rendu`, ajoutez un terrain `Swamp` qui enlève un point d'énergie. Déclarez-le dans `permits`, puis compilez avant de modifier la vue. Quel fichier le compilateur signale-t-il ? Ajoutez ensuite le symbole `~` et remplacez une case de la grille pour observer l'effet.
2. Comparez le même ajout dans `04_visiteur`. Repérez les méthodes à ajouter à `CellVisitor`, `RenderVisitor` et `ActionVisitor`, ainsi que les méthodes que `Swamp` doit implémenter.
3. Imaginez une vue qui écrit le nom du terrain en toutes lettres. Quels fichiers ajouteriez-vous dans les versions avec `switch` et avec Visiteur ?
4. Choisissez deux vérifications à automatiser lors du cours sur les tests unitaires. Pour chacune, notez l'état initial, l'action et le résultat attendu.
