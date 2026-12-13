abstract class Capteur {
    private final String id, unite, type;
    protected double derniereValeur;

    protected Capteur(String id, String unite, String type) {
        this.id = id; this.unite = unite; this.type = type;
    }

    public abstract double lireValeur();

    @Override
    public String toString() {
        return "[Capteur] id=%s, type=%s, unité=%s, dernière valeur=%.1f"
                .formatted(id, type, unite, derniereValeur);
    }

    public String id() { return id; }
}
