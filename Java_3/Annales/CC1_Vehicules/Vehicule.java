abstract class Vehicule {
    private final String id, modele;
    @SuppressWarnings("unused")
    private final double vitesseMax;
    protected double position;

    protected Vehicule(String id, String modele, double vitesseMax) {
        this.id = id; this.modele = modele; this.vitesseMax = vitesseMax;
    }

    public abstract void deplacer();

    public double getPosition() { return position; }

    @Override
    public String toString() {
        return "[Vehicule] id=%s, modèle=%s, position=%.1f km".formatted(id, modele, position);
    }

    public String id() { return id; }
}
