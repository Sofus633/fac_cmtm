class Document {
    private final String reference;
    private final String titre;
    private boolean emprunte;

    Document(String reference, String titre) {
        if (reference == null || reference.isBlank()) {
            throw new IllegalArgumentException("Référence absente");
        }
        if (titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("Titre absent");
        }
        this.reference = reference;
        this.titre = titre;
    }

    String reference() {
        return reference;
    }

    String titre() {
        return titre;
    }

    boolean estEmprunte() {
        return emprunte;
    }

    void emprunter() {
        if (emprunte) {
            throw new DocumentIndisponibleException(titre);
        }
        emprunte = true;
    }

    void rendre() {
        if (!emprunte) {
            throw new IllegalStateException("Document déjà disponible : " + titre);
        }
        emprunte = false;
    }
}
