import java.util.List;

/** Donnees lues dans un fichier JSON de niveau. */
public record NiveauData(String nom, Integer energieMax, List<String> grille) { }
