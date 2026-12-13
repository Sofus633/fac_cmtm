# TP 4 — Exceptions : une médiathèque robuste

Corrigé pour Java 25 ou ultérieur.

## Ouvrir et exécuter

Décompresser l'archive, puis ouvrir le dossier `TP4_corrige` dans VS Code. Choisir un JDK 25 ou ultérieur. Les fichiers `.java` et les trois fichiers de données doivent rester dans ce même dossier.

Lancer `Main.java` depuis VS Code. Ce fichier utilise un `void main()` compact et `IO.println`. Il exécute les démonstrations des exercices 2 à 6. Le fichier `sortie-attendue.txt` contient son affichage complet.

On peut aussi compiler puis exécuter dans un terminal, **depuis le dossier du corrigé** :

```sh
javac -encoding UTF-8 *.java
java Main
```

La résolution des chemins de données se fait depuis le répertoire de travail, pas automatiquement depuis le dossier du fichier Java.

`SansTraitement.java` correspond à l'exercice 1.4. Il se lance séparément :

```sh
java SansTraitement
```

Son arrêt par `DocumentIndisponibleException` est volontaire. Il affiche A puis B, mais jamais C. `Main.java`, lui, termine normalement.

## Fichiers et exercices

| Fichier | Rôle |
| --- | --- |
| `Document.java` | Exercice 1 : identité, disponibilité, emprunt et retour |
| `DocumentIndisponibleException.java` | Refus d'un emprunt déjà effectué |
| `SansTraitement.java` | Expérience sans traitement, exercice 1.4 |
| `Adherent.java` | Exercice 3 : liste des emprunts et limite de trois |
| `LimiteEmpruntsException.java` | Refus du quatrième emprunt |
| `FormatCatalogueException.java` | Exercice 4 : exception contrôlée avec numéro de ligne |
| `Catalogue.java` | Analyse d'une ligne et deux politiques de chargement |
| `BilanChargement.java` | Exercice 6 : documents acceptés et erreurs de format |
| `Main.java` | Démonstrations et messages destinés à l'utilisateur |

## Exercice 1 — Contrat de Document

Les champs `reference` et `titre` sont `final`, car ces informations ne changent pas. Le booléen `emprunte` est initialement `false` par défaut en Java.

Le constructeur vérifie d'abord les arguments. Le test `reference == null || reference.isBlank()` est court-circuité : `isBlank()` n'est jamais appelé si la référence est nulle. Le même raisonnement s'applique au titre.

`emprunter()` vérifie la disponibilité avant de modifier le booléen. `rendre()` vérifie au contraire qu'un emprunt est en cours. Chaque refus laisse l'état inchangé.

Pour la question 1.4, le second appel à `emprunter()` échoue. Les affichages ordinaires sont :

```text
A
B
```

L'objet reste emprunté, car le premier appel avait réussi. La trace d'exception est un diagnostic supplémentaire de Java ; elle ne correspond pas à l'affichage C. Son numéro de ligne dépend du fichier exécuté.

## Exercice 2 — Où placer le traitement ?

Pour la question 2.1, les deux premiers appels à `tenterEmprunt(document)` dans `essaisDocument()` produisent :

```text
Emprunt effectué : Dune
Document déjà emprunté : Dune
Le programme continue.
```

La méthode `tenterEmprunt` est aussi la réponse à la question 2.2. Le message de réussite suit l'appel à `emprunter()` dans le `try` : il n'est atteint que si l'appel réussit. Après `document.rendre()`, un nouvel emprunt réussit.

Pour la question 2.3 :

- **Version A :** aucun nouveau document n'est emprunté. Le premier appel échoue, la boucle entière est quittée et les deux autres appels ne sont pas tentés. Un document est emprunté au total, celui qui l'était déjà au départ.
- **Version B :** deux nouveaux documents sont empruntés. Le traitement est dans la boucle ; après le refus du premier, les itérations suivantes sont exécutées. Les trois documents sont empruntés au total.

`comparerBoucles()` crée deux jeux d'objets distincts pour ne pas fausser la comparaison avec l'état laissé par une première expérience.

## Exercice 3 — Cohérence d'un emprunt

La version incorrecte ajoute le document à la liste de l'adhérent avant de demander l'emprunt. Si le document est déjà indisponible, l'appel suivant échoue mais l'ajout reste effectué. La liste annonce alors un emprunt que cet adhérent n'a pas pu réaliser. Le `catch` de l'appelant n'annule pas cet ajout.

La version corrigée suit l'ordre demandé :

1. refuser `null` ;
2. vérifier la limite ;
3. appeler `document.emprunter()` ;
4. ajouter le document à la liste si l'appel réussit.

Ainsi, pour les refus prévus par le contrat, la liste n'est modifiée qu'après la réussite de l'emprunt. Un quatrième document disponible reste disponible si la limite est atteinte. Un document indisponible n'est pas ajouté à la liste.

L'ordre tranche aussi les cas où plusieurs refus seraient possibles : pour un adhérent ayant déjà trois emprunts, un document non nul est refusé pour la limite avant que sa disponibilité soit examinée. `null` est toujours refusé en premier.

Les deux exceptions métier héritent de `RuntimeException` : le compilateur n'impose ni `catch` ni `throws`. `Adherent` les laisse remonter ; `Main` choisit les messages. Le message destiné à l'utilisateur peut être plus bref que le diagnostic contenu dans l'exception.

Le modèle demandé reste volontairement limité : il ne mémorise pas le propriétaire d'un emprunt et ne définit pas de retour via un adhérent. Après avoir commencé à gérer les emprunts par `Adherent`, on évite donc de rendre directement ses documents sans mettre sa liste à jour. Cette gestion des retours n'est pas demandée dans le TP.

## Exercice 4 — Format d'une ligne et exception contrôlée

`split(";", -1)` conserve les champs vides à la fin. Sans le second argument, `"L003;"` risquerait d'être diagnostiqué comme un défaut du nombre de champs plutôt que comme un titre absent.

Les contrôles sont effectués dans l'ordre demandé : nombre de champs, référence, puis titre. Les espaces aux extrémités sont retirés avant de vérifier les deux champs et de construire le document.

Dans `essaisAnalyse()`, on numérote les six entrées de 1 à 6 :

```text
L001 - Dune
L002 - Le Hobbit
Ligne 3 : titre absent
Ligne 4 : référence absente
Ligne 5 : deux champs attendus
Ligne 6 : deux champs attendus
```

`FormatCatalogueException` hérite d'`Exception`, hors de la branche `RuntimeException`. C'est une exception contrôlée : l'appelant doit la traiter ou la déclarer.

**Question 4.4.** Le traitement de `RuntimeException` ne couvre pas `FormatCatalogueException`. L'exception contrôlée susceptible de sortir reste donc sans traitement ni déclaration, ce que refuse le compilateur. Il faut remplacer le type du traitement :

```java
try {
    Catalogue.analyserLigne("L003;", 3);
} catch (FormatCatalogueException e) {
    IO.println(e.getMessage());
}
```

On pourrait aussi laisser remonter cette exception en la déclarant dans la méthode englobante, mais la question demande ici un traitement.

## Exercice 5 — Arrêter au premier défaut

`charger` ne contient aucun `catch`. Un défaut de format quitte la boucle et la méthode. La liste locale peut déjà contenir des documents, mais elle n'est jamais retournée à l'appelant si une erreur se produit.

Le try-with-resources tente de fermer le lecteur sur les sorties normales et exceptionnelles. Il ne traite pas pour autant l'erreur de format ou de lecture. Le `return` est placé après le bloc : un échec de fermeture empêche également le retour de la liste.

Le fichier valide produit :

```text
4 documents chargés
L001 - Dune
L002 - Le Hobbit
L003 - Fondation
L004 - Les Fourmis
```

Le fichier avec erreurs échoue dès sa deuxième ligne :

```text
Ligne 2 : deux champs attendus
```

Un fichier vide renvoie une liste vide et produit `0 documents chargés`. Un chemin inexistant lance une `IOException`, traitée dans l'interface par `Lecture impossible`.

Pour la question 5.3, les emprunts se trouvent **après l'appel de chargement dans le même `try`**. Si cet appel échoue, le code d'emprunt est sauté. Chaque tentative d'emprunt a son propre traitement, dans la méthode appelée par la boucle : le refus de limite n'abandonne pas le parcours.

Le résultat est trois emprunts pour Alice ; Dune, Le Hobbit et Fondation sont empruntés, Les Fourmis reste disponible. Ce chargement crée de nouveaux documents, indépendants des objets utilisés dans les expériences précédentes.

## Exercice 6 — Poursuivre avec un bilan

Le `catch (FormatCatalogueException e)` est placé dans la boucle, autour de l'analyse de la ligne. Un défaut ajoute un message à la liste des erreurs ; ensuite, le compteur avance et la lecture continue. Placer ce traitement autour de la boucle empêcherait de poursuivre après la première ligne rejetée.

Les appels à `readLine()` restent en dehors du traitement de format. Une `IOException` interrompt donc la méthode et se propage ; aucun bilan partiel n'est retourné. La fermeture du lecteur est toujours prise en charge par le try-with-resources.

Le résultat pour le fichier avec erreurs est :

```text
3 documents chargés
L001 - Dune
L002 - Le Hobbit
L004 - Les Fourmis
3 lignes rejetées
Ligne 2 : deux champs attendus
Ligne 4 : titre absent
Ligne 5 : référence absente
```

Le fichier vide donne `0 documents chargés` puis `0 lignes rejetées`. Un chemin inexistant donne `Lecture impossible`.

La nouvelle méthode ne déclare plus `FormatCatalogueException`, car elle traite toutes celles provenant de l'analyse. Elle déclare encore `IOException`, qu'elle ne traite pas.

Retourner une liste vide après n'importe quelle exception ferait perdre la différence entre un fichier réellement vide et une lecture impossible. Ici, le succès est représenté par un bilan ; l'échec de lecture reste signalé par une exception. Un bilan contenant zéro document et plusieurs erreurs décrit encore une troisième situation : le fichier a été lu, mais toutes ses lignes ont été rejetées.

Le record fourni conserve les listes reçues : un record ne rend pas automatiquement leur contenu immuable. Cela respecte la déclaration de l'énoncé ; aucune immutabilité supplémentaire n'est nécessaire à cet exercice.

## Vérification de ce corrigé

Les scénarios de démonstration et 41 vérifications ont été exécutés : arguments invalides, emprunts et retours, refus préservant les états, priorité des validations, espaces de bord, champs vides, lignes blanches, arrêt au premier défaut, poursuite après rejet, fichier vide, fichier absent et erreur de décodage UTF-8.

L'environnement de vérification fournit Java 17. Les classes métier et le record ont été compilés sans modification. Pour exécuter les démonstrations, une copie temporaire a remplacé les fichiers compacts par des classes avec un point d'entrée classique et `IO.println` par `System.out.println`. **La syntaxe Java 25 des fichiers livrés n'a donc pas été compilée directement dans cet environnement.** `sortie-attendue.txt` est l'affichage obtenu lors de cette vérification.
