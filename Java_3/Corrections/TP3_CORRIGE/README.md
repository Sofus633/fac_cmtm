# TP 3 — Corrigé : comportements et commandes

## Utilisation

Deux versions complètes sont proposées :

- `principal/` : les parties 1 à 5 de la feuille ;
- `principal+commande_vide/` : le même programme, avec le troisième résultat `CommandeVide` et le critère qui recherche les commandes contenant une souris.

Ouvrir **un seul de ces dossiers** dans VS Code. Les deux versions utilisent les mêmes noms de types : ne pas réunir leurs fichiers ni les compiler ensemble.

Avec un **JDK 25 ou ultérieur**, dans le dossier choisi :

```sh
javac *.java
java Main
```

Aucune bibliothèque externe, déclaration de package ou option de prévisualisation n'est nécessaire. `Main.java` utilise un fichier source compact, `void main()` et `IO.println`. Tous les autres types publics ont leur propre fichier.

Le programme exécute les vérifications dans l'ordre de la feuille. Les petites méthodes de `Main` servent à regrouper les étapes ; il n'était pas demandé aux étudiants de reproduire exactement cette organisation.

## 1. Records et liste de lignes

`Produit` et `LigneCommande` regroupent des valeurs. Les accesseurs, `equals`, `hashCode` et `toString` sont fournis par le record.

Deux produits de même nom et de même prix sont égaux selon `equals`, même lorsqu'ils ont été construits séparément. `==` compare les références : dans la démonstration, il retourne `false`.

Le constructeur compact de `Commande` remplace le paramètre `lignes` par `List.copyOf(lignes)`. Le champ recevra cette référence à la fin du constructeur. La liste conservée n'est pas modifiable et ne reflète pas les changements de la liste d'origine. Les lignes et leurs produits ne sont pas copiés, ce qui convient ici puisqu'ils sont immuables.

`total()` utilise une boucle et `montant()`. Pour une liste vide, l'accumulateur reste à `0.0`.

Comme dans l'énoncé, les données sont supposées valides. Le corrigé n'ajoute pas de validations ni de gestion d'exceptions.

## 2. Classe nommée, classe anonyme et lambda

`ActionCommande` déclare une seule méthode abstraite : `void executer(Commande commande)`. Elle est donc fonctionnelle.

Les trois écritures fournissent le comportement de cette méthode. `pourChaque` garde le même parcours : il appelle `executer` pour chaque commande, dans l'ordre. Le corps d'une lambda n'est pas exécuté lors de sa définition ; il est exécuté lorsque le parcours appelle l'action.

Le type attendu `ActionCommande` permet de déduire que le paramètre `c` d'une lambda est une `Commande` et que l'action ne retourne pas de valeur.

`this::afficherCommande` réutilise une méthode de l'instance courante de `Main`. Ici, `main` est une méthode d'instance, ce qui permet cette écriture.

## 3. Changer le critère, conserver le parcours

`CritereCommande` décrit un test qui retourne un booléen. `selectionner` crée une nouvelle liste, y ajoute les commandes retenues et conserve leur ordre. Les commandes elles-mêmes sont partagées ; la liste d'entrée reste inchangée.

Les critères demandés retiennent respectivement :

| Critère | Clients retenus |
| --- | --- |
| Total au moins égal à 100 | Alice, Bob |
| Nom commençant par A | Alice, Anna |
| Au moins deux lignes | Alice |
| Toujours faux | Aucun |

La variable locale `seuil` est lue par la lambda. Elle doit être finale ou effectivement finale : ajouter une réaffectation rend cette capture invalide. Il n'est pas nécessaire d'écrire le mot-clé `final` si l'on ne réaffecte jamais la variable.

## 4. Recherche et pattern matching

Dans la version principale, une recherche retourne toujours l'un des deux résultats :

- `LigneTrouvee`, qui contient la première ligne correspondante ;
- `ProduitAbsent`, qui conserve le nom recherché.

La comparaison ignore la casse. Le retour dans la boucle garantit que la première occurrence est choisie. Sur une commande vide, la version principale retourne `ProduitAbsent`.

`RechercheLigne` est scellée et ses deux implémentations sont des records, donc finales. Le compilateur connaît les cas possibles et vérifie l'exhaustivité du switch. Aucun `default` n'est nécessaire. Les résultats retournés ici sont non nuls.

`decrireTypes` illustre les motifs de type : `LigneTrouvee t` donne accès au résultat entier, puis `t.ligne()` donne accès à son composant. `decrire` illustre les motifs de record : `LigneTrouvee(LigneCommande ligne)` donne directement accès au composant. Les messages sont identiques.

La méthode `decrireLigne` évite de répéter la construction du même message. Elle ne réalise pas d'affichage : elle retourne une chaîne.

## 5. Résultats à retrouver

Les montants des commandes sont `130.0`, `200.0` et `60.0`. Pour la recherche de souris :

```text
Alice -> Souris : 1 x 30.0 = 30.0
Bob -> Produit absent : Souris
Anna -> Souris : 2 x 30.0 = 60.0
```

Le test avec deux lignes de souris doit retourner celle de quantité `1`, et non celle de quantité `3`.

## 6. Commande vide

Les seuls fichiers modifiés sont `RechercheLigne.java`, `Commande.java` et `Main.java`. Le fichier `CommandeVide.java` est ajouté.

La recherche distingue désormais une commande sans ligne d'une commande non vide ne contenant pas le produit. Les deux méthodes de description doivent donc traiter un troisième cas. Dans l'exercice, ajouter le type dans `permits` avant de compléter les switches provoque l'erreur d'exhaustivité attendue.

Le critère `contientSouris` est une lambda dont le corps est un switch expression. La flèche de la lambda introduit le test ; les flèches du switch introduisent ses branches. Ce critère retourne `true` uniquement pour `LigneTrouvee` et sélectionne Alice et Anna.

## Vérification du corrigé

Les classes du modèle et les parcours ont été compilés et vérifiés dans l'environnement disponible (Java 17) : totaux, copie de liste, critères, ordre, absence de modification de l'entrée, recherche sans tenir compte de la casse, première occurrence et commande vide. Cette vérification ne couvre pas l'exécution des `Main.java` en Java 25 : les fichiers compacts, `IO.println` et les motifs de record ont été relus, mais l'environnement ne dispose pas de ce JDK.
