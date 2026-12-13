# Éléments de correction

## 1. Dimensions

Après le chargement, dans le `try` de `Main` :

```java
System.out.println("Lignes : " + niveau.grille().size());
System.out.println("Colonnes : " + niveau.grille().get(0).length());
```

La méthode `verifier` garantit que la grille contient une première ligne et que toutes les lignes ont la même longueur.

## 2. Position du robot

Une méthode à ajouter dans `Main` :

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
    System.out.println("Aucun robot trouve.");
}
```

Appelez `afficherRobot(niveau);` après le chargement. Le niveau fourni donne ligne 1, colonne 1. Le chargeur de ce tutoriel ne vérifie pas encore qu'il y a exactement un robot : cette validation fait partie du projet.

## 3 et 4. Fichiers invalides

Une ligne plus courte provoque `La grille doit etre rectangulaire.` Une énergie nulle provoque `L'energie maximale doit etre positive.`. Ces essais doivent être réalisés sur des copies des niveaux.

## 5. Conversion vers le modèle

Une classe chargée de construire le niveau peut parcourir les chaînes lues et créer les objets de la grille et du robot. Cette traduction a lieu après lecture et validation. Les règles de déplacement utilisent ensuite les opérations du modèle, sans comparer les caractères du fichier.
