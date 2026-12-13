record Mesure<T extends Number>(String capteurId, T valeur, long timestamp)
        implements Comparable<Mesure<T>> {

    Mesure(String capteurId, T valeur) {
        this(capteurId, valeur, System.currentTimeMillis());
    }

    @Override
    public int compareTo(Mesure<T> autre) {
        return Double.compare(valeur.doubleValue(), autre.valeur.doubleValue());
    }

    @Override
    public String toString() {
        return "[Mesure] capteur=%s, valeur=%s, timestamp=%d"
                .formatted(capteurId, valeur, timestamp);
    }
}
