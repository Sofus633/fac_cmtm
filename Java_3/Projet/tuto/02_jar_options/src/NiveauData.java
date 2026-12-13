import java.util.List;

/** Une representation du fichier, independante du modele du jeu. */
public record NiveauData(String nom, int energieMax, List<String> grille) {
    public NiveauData {
        grille = List.copyOf(grille);
    }
}
