class Drone extends Vehicule implements Rechargeable {
    private int niveauBatterie = 100;

    Drone(String id, String modele, double vitesseMax) {
        super(id, modele, vitesseMax);
    }

    @Override public void deplacer() {
        double distance = 3 + Math.random() * 5;
        position += distance;
        niveauBatterie = Math.max(0, niveauBatterie - (int)(distance * 2));
    }

    @Override public void recharger() { niveauBatterie = 100; System.out.println("Recharge de " + id() + " effectuée"); }
    @Override public int getNiveauBatterie() { return niveauBatterie; }

    @Override public String toString() {
        return "[Drone] id=%s, batterie=%d%%, position=%.1f km".formatted(id(), niveauBatterie, position);
    }
}
