# TP1 — Formes géométriques

Ce dossier contient la version **étudiant** du TP1.

## Organisation

- `sujet/TP1_formes.tex` : sujet LaTeX.
- `code/etape1_simple/` : fichiers de départ de l'étape 1.
- `code/etape2_formes/` : uniquement les nouveaux fichiers de l'étape 2.
- `code/etape3_affichage/` : uniquement les nouveaux fichiers de l'étape 3.

Les étapes 2 et 3 sont volontairement **incomplètes** : il faut y copier les fichiers réalisés à l'étape précédente, comme indiqué dans le sujet.

L'étape 1 demande également de valider les paramètres des constructeurs : les dimensions d'un rectangle et le rayon d'un cercle doivent être strictement positifs. Ces vérifications doivent rester présentes après les refactorisations.

Aucun `package` n'est utilisé dans ce TP.

## Compilation

Le sujet utilise l'écriture moderne du cours (`void main()` et `IO.println(...)`).
Utiliser la version de Java installée pour le cours (Java 25 ou ultérieur).

Depuis le dossier d'une étape, une fois tous les fichiers nécessaires présents :

```bash
javac *.java
java Main
```

Pour l'étape 3 :

```bash
javac *.java
java MainSwing
```
