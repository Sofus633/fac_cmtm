final class Forest implements Cell {
    @Override
    public void action(Player player) {
        player.removeEnergy(2);
    }

    @Override
    public char render() {
        return 'F';
    }
}
