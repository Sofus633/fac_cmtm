import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ChargeurNiveau {
    public static NiveauData charger(Path chemin) throws IOException {
        NiveauData niveau;
        try (var lecteur = Files.newBufferedReader(chemin, StandardCharsets.UTF_8)) {
            niveau = new Gson().fromJson(lecteur, NiveauData.class);
        } catch (JsonParseException e) {
            throw new IllegalArgumentException("Impossible de lire le JSON : " + e.getMessage(), e);
        }
        verifier(niveau);
        return niveau;
    }

    private static void verifier(NiveauData niveau) {
        if (niveau == null) {
            throw new IllegalArgumentException("Le niveau est vide.");
        }
        if (niveau.nom() == null || niveau.nom().isBlank()) {
            throw new IllegalArgumentException("Le nom du niveau est manquant.");
        }
        if (niveau.energieMax() == null || niveau.energieMax() <= 0) {
            throw new IllegalArgumentException("L'energie maximale doit etre positive.");
        }
        if (niveau.grille() == null || niveau.grille().isEmpty()) {
            throw new IllegalArgumentException("La grille est absente ou vide.");
        }
        String premiere = niveau.grille().get(0);
        if (premiere == null || premiere.isEmpty()) {
            throw new IllegalArgumentException("Une ligne de la grille est absente ou vide.");
        }
        int largeur = premiere.length();
        for (String ligne : niveau.grille()) {
            if (ligne == null || ligne.length() != largeur) {
                throw new IllegalArgumentException("La grille doit etre rectangulaire.");
            }
        }
    }
}
