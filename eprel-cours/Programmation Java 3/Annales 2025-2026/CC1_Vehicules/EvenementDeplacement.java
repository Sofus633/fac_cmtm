record EvenementDeplacement<T extends Vehicule>(T vehicule, double distance, long timestamp) {
    EvenementDeplacement(T vehicule, double distance) {
        this(vehicule, distance, System.currentTimeMillis());
    }

    @Override public String toString() {
        return "[Evenement] véhicule=%s, distance=%.1f km, timestamp=%d"
                .formatted(vehicule.id(), distance, timestamp);
    }
}
