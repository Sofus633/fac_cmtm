import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class Catalogue {
    static Document analyserLigne(String ligne, int numeroLigne)
            throws FormatCatalogueException {
        // -1 conserve notamment le titre vide de "L003;".
        String[] champs = ligne.split(";", -1);
        if (champs.length != 2) {
            throw new FormatCatalogueException(numeroLigne, "deux champs attendus");
        }
        String reference = champs[0].strip();
        String titre = champs[1].strip();
        if (reference.isEmpty()) {
            throw new FormatCatalogueException(numeroLigne, "référence absente");
        }
        if (titre.isEmpty()) {
            throw new FormatCatalogueException(numeroLigne, "titre absent");
        }
        return new Document(reference, titre);
    }

    static List<Document> charger(Path chemin)
            throws IOException, FormatCatalogueException {
        var documents = new ArrayList<Document>();
        try (var lecteur = Files.newBufferedReader(chemin)) {
            String ligne = lecteur.readLine();
            int numero = 1;
            while (ligne != null) {
                documents.add(analyserLigne(ligne, numero));
                numero++;
                ligne = lecteur.readLine();
            }
        }
        // Ce retour n'est atteint que si lecture ET fermeture réussissent.
        return documents;
    }

    static BilanChargement chargerAvecBilan(Path chemin) throws IOException {
        var documents = new ArrayList<Document>();
        var erreurs = new ArrayList<String>();
        try (var lecteur = Files.newBufferedReader(chemin)) {
            String ligne = lecteur.readLine();
            int numero = 1;
            while (ligne != null) {
                try {
                    documents.add(analyserLigne(ligne, numero));
                } catch (FormatCatalogueException e) {
                    erreurs.add(e.getMessage());
                }
                // Même une ligne rejetée compte et doit être dépassée.
                numero++;
                ligne = lecteur.readLine();
            }
        }
        return new BilanChargement(documents, erreurs);
    }
}
