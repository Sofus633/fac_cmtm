final class Player {
    private Position position;
    private int energy;

    Player(Position position, int energy) {
        this.position = position;
        this.energy = energy;
    }

    Position position() {
        return position;
    }

    int energy() {
        return energy;
    }

    void setPosition(Position position) {
        this.position = position;
    }

    void addEnergy(int amount) {
        energy += amount;
    }

    void removeEnergy(int amount) {
        energy -= amount;
    }
}
