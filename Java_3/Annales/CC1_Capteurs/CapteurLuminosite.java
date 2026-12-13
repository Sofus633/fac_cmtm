class CapteurLuminosite extends Capteur implements Rechargeable {
    private int niveauBatterie = 100;
    CapteurLuminosite(String id) { super(id, "lux", "Luminosité"); }

    @Override public double lireValeur() {
        derniereValeur = Math.random() * 1000;
        niveauBatterie -= 10;
        return derniereValeur;
    }

    @Override public void recharger() { niveauBatterie = 100; System.out.println("Recharge de " + id() + " effectuée"); }
    @Override public int getNiveauBatterie() { return niveauBatterie; }
}
