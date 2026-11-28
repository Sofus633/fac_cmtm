# TP 4 — Exceptions : explications de la correction

Ce document explique les choix de la solution attendue et les résultats des essais. Les classes, signatures, exceptions et messages demandés sont ceux du sujet initial. La révision de l'énoncé transforme les questions de compréhension en remarques expliquées et conserve les exercices de programmation. Elle ne demande pas de modifier la solution fonctionnelle du TP. Le corrigé existant n'étant pas joint, il n'a pas été comparé fichier par fichier.

## 1. Document : valider puis modifier

Le constructeur vérifie séparément la référence et le titre : une valeur `null` ou blanche est refusée par `IllegalArgumentException`. Tester `null` avant d'appeler `isBlank()` évite une `NullPointerException`. Les deux champs sont privés et `final` ; le booléen d'emprunt est initialement faux.

`DocumentIndisponibleException` hérite de `RuntimeException`. Son constructeur appelle `super(...)` pour conserver un message contenant le titre. L'exception peut ainsi être diagnostiquée même si l'interface construit son propre message.

Dans `emprunter()`, vérifier d'abord si le document est déjà emprunté. En cas de refus, lancer l'exception avant toute modification. Sinon, passer le booléen à vrai. Dans `rendre()`, vérifier de même que le document est emprunté avant de passer le booléen à faux ; un retour impossible lance `IllegalStateException`.

### Premier essai sans interception

| Instruction | Effet |
| --- | --- |
| Création de Dune | Document disponible |
| `IO.println("A")` | Affiche A |
| Premier `document.emprunter()` | Le document devient emprunté |
| `IO.println("B")` | Affiche B |
| Second `document.emprunter()` | Lance `DocumentIndisponibleException` |
| `IO.println("C")` | Instruction non exécutée |

La console montre A et B ainsi qu'un diagnostic d'exception non interceptée. Le document reste emprunté au moment où l'exécution s'interrompt. L'exception ne revient pas sur le premier emprunt. « Sans traitement d'exception » signifie ici qu'on n'ajoute pas de `try/catch` autour de ces appels.

## 2. Intercepter au niveau qui permet de poursuivre

Le message de réussite est placé après `document.emprunter()` dans le `try`. Si l'appel échoue, ce message est sauté et le `catch (DocumentIndisponibleException e)` affiche le refus. Le message « Le programme continue. » est placé après le traitement.

`tenterEmprunt(Document document)` regroupe cette tentative et son affichage dans `Main.java`. Les classes métier ne font aucun affichage. Avec un document neuf, les essais produisent une réussite, un refus, puis une nouvelle réussite après le retour.

Dans la version A, le `catch` entoure toute la boucle. Le refus du premier document provoque la sortie de la boucle : les deux suivants restent disponibles. Dans la version B, chaque itération possède son traitement. Le premier refus n'empêche pas les deux emprunts suivants.

| Organisation | Nouveaux emprunts réussis | Documents empruntés à la fin |
| --- | ---: | ---: |
| A : traitement autour de la boucle | 0 | 1 |
| B : traitement dans la boucle | 2 | 3 |

Il faut créer de nouveaux objets pour comparer les versions dans les mêmes conditions.

## 3. Adherent : éviter une modification avant un refus

L'adhérent conserve son nom et une `ArrayList<Document>` initialement vide. `nombreEmprunts()` renvoie la taille de cette liste. La limite est de trois documents.

La version volontairement incorrecte ajoute le document à la liste avant d'appeler `document.emprunter()`. Si le document est indisponible, l'exception laisse cet ajout en place. Le nombre d'emprunts augmente alors que l'opération a échoué. Le `catch` de l'appelant ne répare pas la liste.

La version correcte suit cet ordre :

1. Refuser `null` par `IllegalArgumentException`.
2. Refuser une liste ayant déjà trois éléments par `LimiteEmpruntsException`.
3. Appeler `document.emprunter()`.
4. Ajouter le document à la liste après la réussite de cet appel.

La méthode ne contient pas de `catch` : l'appelant reçoit l'exception et décide du message. Une exception non contrôlée n'impose pas de clause `throws`.

Cet ordre donne aussi une priorité aux refus : un argument `null` est refusé avant la vérification de la limite ; avec un argument non nul et une limite atteinte, on ne tente pas d'emprunter le document. Les erreurs graves de la JVM sont hors du contrat étudié.

| Essai | Résultat attendu |
| --- | --- |
| Trois documents disponibles | Trois emprunts réussis |
| Quatrième document disponible | Refus de limite ; document toujours disponible ; taille 3 |
| Document indisponible avec de la place | Refus de disponibilité ; taille inchangée |
| Argument `null` | `IllegalArgumentException` ; taille inchangée |

Le message de limite attendu est `Limite d'emprunts atteinte`. Les essais sont indépendants : utiliser des objets adaptés à chaque situation.

## 4. Analyser une ligne et déclarer une exception contrôlée

`FormatCatalogueException` hérite directement de `Exception`. Son constructeur transmet à `super` le message construit à partir du numéro et du détail, par exemple `Ligne 3 : titre absent`.

`analyserLigne` procède dans l'ordre imposé :

1. Découper avec `split(";", -1)`.
2. Exiger exactement deux champs.
3. Retirer les espaces de bord avec `strip()`.
4. Vérifier que la référence n'est pas vide.
5. Vérifier que le titre n'est pas vide.
6. Construire et retourner le `Document`.

Le second argument de `split` conserve le titre vide de `L003;`. Sans lui, ce cas pourrait être diagnostiqué comme un mauvais nombre de champs. L'ordre des vérifications rend le message déterministe, notamment pour `;` : la référence absente est signalée en premier.

| Ligne analysée | Résultat ou détail de l'erreur |
| --- | --- |
| `L001;Dune` | Document L001, Dune |
| ` L002 ; Le Hobbit ` | Document L002, Le Hobbit |
| `L003;` | `titre absent` |
| `;Fondation` | `référence absente` |
| `ligne incorrecte` | `deux champs attendus` |
| `L004;Les;Fourmis` | `deux champs attendus` |

Chaque message d'erreur est préfixé par le numéro transmis à la méthode. Aucun numéro particulier n'est imposé pour la série de tests de la question 4.3.

### Correction du traitement de la question 4.4

```java
try {
    Catalogue.analyserLigne("L003;", 3);
} catch (FormatCatalogueException e) {
    IO.println(e.getMessage());
}
```

Le résultat est `Ligne 3 : titre absent`. Le `catch (RuntimeException e)` de l'extrait initial est légal en lui-même, mais il ne couvre pas cette exception contrôlée. Sans autre déclaration ou traitement, l'extrait initial ne compile pas.

## 5. Chargement strict et fermeture du lecteur

`charger(Path chemin)` construit une liste locale, ouvre un `BufferedReader` avec `Files.newBufferedReader(chemin)` dans un try-with-resources et lit jusqu'à ce que `readLine()` renvoie `null`. La première ligne porte le numéro 1. Chaque document issu de `analyserLigne` est ajouté à la liste. Le retour de la liste intervient après la sortie du try-with-resources.

La méthode ne traite ni `IOException` ni `FormatCatalogueException` : elle déclare les deux. Au premier défaut, aucune liste n'est retournée. Les documents déjà créés dans la liste locale ne sont pas « annulés », mais cette liste n'est pas transmise à l'appelant.

Le try-with-resources ferme le lecteur acquis lors de la sortie du bloc, y compris lorsqu'une analyse échoue. Une erreur d'ouverture signifie qu'aucun lecteur n'a été acquis par ce bloc. Une erreur de fermeture peut également produire une `IOException` ; si une exception était déjà en cours, l'erreur de fermeture peut lui être attachée comme exception supprimée.

Dans `Main.java`, les deux traitements sont distincts : `IOException` donne `Lecture impossible`, tandis que `FormatCatalogueException` donne son propre message.

Avec le fichier valide, quatre documents sont chargés et affichés dans l'ordre. Avec le fichier incorrect, le chargement s'arrête à la ligne 2 et affiche `Ligne 2 : deux champs attendus`. Un chemin inexistant provoque le traitement d'entrée-sortie.

Les emprunts sont placés après le chargement, dans le même `try`. Ils ne sont donc exécutés qu'après un chargement réussi. Le traitement de `LimiteEmpruntsException` est situé à l'intérieur de la boucle d'emprunts. Avec un adhérent neuf et le catalogue valide, les trois premiers documents deviennent empruntés, le quatrième reste disponible et le nombre final vaut 3.

Les chemins relatifs dépendent du répertoire de travail du programme. Si un fichier préparé semble introuvable, vérifier ce répertoire et le nom exact du fichier.

## 6. Chargement avec bilan : récupérer les erreurs de format

`BilanChargement` regroupe les documents et les messages d'erreur. Ses accesseurs `documents()` et `erreurs()` sont générés par le record. Le sujet n'exige pas de copie défensive des listes.

`chargerAvecBilan(Path chemin)` conserve deux listes locales. Pour chaque ligne, le `try/catch` porte sur l'analyse et l'ajout du document. Une `FormatCatalogueException` ajoute seulement son message à la liste des erreurs. La lecture de la ligne suivante reste en dehors de ce traitement de format, et le compteur avance pour toutes les lignes, même rejetées.

Le try-with-resources entoure l'ensemble de la lecture. Le bilan est retourné après la fermeture du lecteur. Une `IOException` se propage : aucun bilan partiel n'est retourné, y compris si des lignes avaient déjà été acceptées.

Pour le fichier incorrect, le bilan contient :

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

Un fichier vide donne deux listes vides. Une ligne vide, en revanche, est rejetée avec le détail `deux champs attendus`. Un chemin inexistant provoque `IOException` et le message `Lecture impossible` dans l'appelant.

`FormatCatalogueException` ne figure plus dans la clause `throws` puisque chaque occurrence est interceptée dans la méthode. `IOException` y reste. On distingue ainsi trois résultats : chargement sans rejet, chargement avec rejets de format, et échec d'entrée-sortie. Renvoyer une liste vide après n'importe quelle exception ferait perdre cette information.

## Repères pour utiliser le corrigé existant

Les types demandés restent `Document`, `DocumentIndisponibleException`, `Adherent`, `LimiteEmpruntsException`, `FormatCatalogueException`, `Catalogue`, `BilanChargement` et le fichier compact `Main.java`. Aucun nouveau comportement métier n'est demandé. Les affichages d'états servent uniquement à observer les essais déjà demandés. La méthode incorrecte reste un exemple commenté, sans demande d'implémentation. La méthode finale correcte et les sorties attendues sont inchangées.
