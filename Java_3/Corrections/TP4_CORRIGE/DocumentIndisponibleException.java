class DocumentIndisponibleException extends RuntimeException {
    DocumentIndisponibleException(String titre) {
        super("Document déjà emprunté : " + titre);
    }
}
