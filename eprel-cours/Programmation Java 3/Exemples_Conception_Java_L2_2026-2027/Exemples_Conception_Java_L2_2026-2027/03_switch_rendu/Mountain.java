final class Mountain implements Cell {
    @Override
    public void action(Player player) {
        player.removeEnergy(3);
    }
}
