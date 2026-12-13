class Camion extends Vehicule implements Transporteur {
    private double chargeActuelle = 0;
    private final double capaciteMax = 1000;

    Camion(String id, String modele, double vitesseMax) {
        super(id, modele, vitesseMax);
    }

    @Override public void deplacer() {
        double distance = 0.5 + Math.random() * 1.5;
        position += distance;
    }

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
        return "[Camion] id=%s, position=%.1f km, charge=%.1f kg".formatted(id(), position, chargeActuelle);
    }
}
