class CapteurHumidite extends Capteur {
    CapteurHumidite(String id) { super(id, "%", "Humidité"); }

    @Override public double lireValeur() {
        return derniereValeur = Math.random() * 100;
    }
}
