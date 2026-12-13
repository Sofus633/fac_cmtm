class FormatCatalogueException extends Exception {
    FormatCatalogueException(int numeroLigne, String detail) {
        super("Ligne " + numeroLigne + " : " + detail);
    }
}
