class CapteurTemperature extends Capteur implements Rechargeable {
    private int niveauBatterie = 100;
    CapteurTemperature(String id) { super(id, "°C", "Température"); }

    @Override public double lireValeur() {
        derniereValeur = -10 + Math.random() * 50;
        niveauBatterie -= 5;
        return derniereValeur;
    }

    @Override public void recharger() { niveauBatterie = 100; System.out.println("Recharge de " + id() + " effectuée"); }
    @Override public int getNiveauBatterie() { return niveauBatterie; }
}
