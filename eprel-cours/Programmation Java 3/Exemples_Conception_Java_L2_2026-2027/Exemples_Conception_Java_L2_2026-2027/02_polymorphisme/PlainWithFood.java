final class PlainWithFood implements Cell {
    @Override
    public void action(Player player) {
        player.addEnergy(3);
    }

    @Override
    public char render() {
        return '+';
    }
}
