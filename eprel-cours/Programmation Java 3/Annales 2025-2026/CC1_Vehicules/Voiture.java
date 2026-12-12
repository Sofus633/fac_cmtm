class Voiture extends Vehicule implements Rechargeable, Transporteur {
    private int niveauBatterie = 100;
    private double chargeActuelle = 0;
    private final double capaciteMax = 200;

    Voiture(String id, String modele, double vitesseMax) {
        super(id, modele, vitesseMax);
    }

    @Override public void deplacer() {
        double distance = 1 + Math.random() * 4;
        position += distance;
        niveauBatterie = Math.max(0, niveauBatterie - (int)(distance * 2));
    }

    @Override public void recharger() { niveauBatterie = 100; System.out.println("Recharge de " + id() + " effectuée"); }
    @Override public int getNiveauBatterie() { return niveauBatterie; }

    @Override public void charger(double poids) {
        if (chargeActuelle + poids > capaciteMax) {
            chargeActuelle = capaciteMax;
            System.out.println("Tentative de surcharge : capacité maximale atteinte (" + capaciteMax + " kg)");
        } else {
            chargeActuelle += poids;
            System.out.println("Chargement de " + poids + " kg dans " + id() + " (charge actuelle : " + chargeActuelle + " kg)");
        }
    }

    @Override public void decharger() { chargeActuelle = 0; System.out.println("Déchargement complet du véhicule " + id()); }
    @Override public double getChargeActuelle() { return chargeActuelle; }

    @Override public String toString() {
        return "[Voiture] id=%s, batterie=%d%%, position=%.1f km, charge=%.1f kg"
                .formatted(id(), niveauBatterie, position, chargeActuelle);
    }
}
