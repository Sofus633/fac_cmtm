final class Mountain implements Cell {
    @Override
    public void action(Player player) {
        player.removeEnergy(3);
    }

    @Override
    public <R> R accept(CellVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
