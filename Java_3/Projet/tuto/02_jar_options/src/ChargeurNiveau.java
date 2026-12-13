import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/** Lecture et validation du format des niveaux du projet. */
public final class ChargeurNiveau {
    private ChargeurNiveau() { }

    public static NiveauData charger(Path fichier) throws IOException {
        String texte = Files.readString(fichier, StandardCharsets.UTF_8);
        try {
            JsonElement racine = JsonParser.parseString(texte);
            if (!racine.isJsonObject()) {
                throw new IllegalArgumentException("La racine doit etre un objet JSON.");
            }
            JsonObject objet = racine.getAsJsonObject();
            String nom = lireChaine(objet.get("nom"), "nom");
            if (nom.isBlank()) {
                throw new IllegalArgumentException("Le nom ne peut pas etre vide.");
            }
            int energie = lireEntierPositif(objet.get("energieMax"));
            JsonElement grilleElement = objet.get("grille");
            if (grilleElement == null || !grilleElement.isJsonArray()) {
                throw new IllegalArgumentException("grille doit etre un tableau de chaines.");
            }
            JsonArray lignes = grilleElement.getAsJsonArray();
            if (lignes.size() == 0) {
                throw new IllegalArgumentException("La grille ne peut pas etre vide.");
            }
            var grille = new ArrayList<String>();
            int largeur = -1;
            int robots = 0;
            int colis = 0;
            int livraisons = 0;
            String symboles = "#.RPDCKX";
            for (JsonElement ligneElement : lignes) {
                String ligne = lireChaine(ligneElement, "ligne de grille");
                if (largeur == -1) largeur = ligne.length();
                if (largeur == 0 || ligne.length() != largeur) {
                    throw new IllegalArgumentException("La grille doit etre rectangulaire et non vide.");
                }
                for (int i = 0; i < ligne.length(); i++) {
                    char symbole = ligne.charAt(i);
                    if (symboles.indexOf(symbole) < 0) {
                        throw new IllegalArgumentException("Symbole inconnu : " + symbole);
                    }
                    if (symbole == 'R') robots++;
                    if (symbole == 'P') colis++;
                    if (symbole == 'D') livraisons++;
                }
                grille.add(ligne);
            }
            if (robots != 1 || colis == 0 || livraisons == 0) {
                throw new IllegalArgumentException("Il faut un robot, un colis et une livraison au minimum.");
            }
            return new NiveauData(nom, energie, grille);
        } catch (JsonParseException e) {
            throw new IllegalArgumentException("Fichier JSON invalide : " + e.getMessage(), e);
        }
    }

    private static String lireChaine(JsonElement element, String nom) {
        if (element == null || !element.isJsonPrimitive()
                || !element.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException(nom + " doit etre une chaine.");
        }
        return element.getAsString();
    }

    private static int lireEntierPositif(JsonElement element) {
        if (element == null || !element.isJsonPrimitive()) {
            throw new IllegalArgumentException("energieMax doit etre un entier positif.");
        }
        JsonPrimitive valeur = element.getAsJsonPrimitive();
        if (!valeur.isNumber() || !valeur.toString().matches("-?(0|[1-9][0-9]*)")) {
            throw new IllegalArgumentException("energieMax doit etre un entier positif.");
        }
        try {
            int energie = new BigInteger(valeur.toString()).intValueExact();
            if (energie <= 0) throw new IllegalArgumentException("energieMax doit etre positif.");
            return energie;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("energieMax est trop grand.", e);
        }
    }
}
