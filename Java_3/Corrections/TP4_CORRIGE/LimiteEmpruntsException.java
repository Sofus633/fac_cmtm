class LimiteEmpruntsException extends RuntimeException {
    LimiteEmpruntsException(String nom) {
        super(nom + " a atteint sa limite de trois emprunts");
    }
}
