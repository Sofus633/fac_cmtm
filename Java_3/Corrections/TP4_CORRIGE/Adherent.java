import java.util.ArrayList;

class Adherent {
    private static final int LIMITE_EMPRUNTS = 3;
    private final String nom;
    private final ArrayList<Document> emprunts = new ArrayList<>();

    Adherent(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Nom absent");
        }
        this.nom = nom;
    }

    String nom() {
        return nom;
    }

    int nombreEmprunts() {
        return emprunts.size();
    }

    void emprunter(Document document) {
        if (document == null) {
            throw new IllegalArgumentException("Document absent");
        }
        if (emprunts.size() >= LIMITE_EMPRUNTS) {
            throw new LimiteEmpruntsException(nom);
        }
        // Si cet appel refuse l'emprunt, la liste reste inchangée.
        document.emprunter();
        emprunts.add(document);
    }
}
