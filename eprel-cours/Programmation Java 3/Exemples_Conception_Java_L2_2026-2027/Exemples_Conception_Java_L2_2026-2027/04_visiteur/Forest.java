final class Forest implements Cell {
    @Override
    public void action(Player player) {
        player.removeEnergy(2);
    }

    @Override
    public <R> R accept(CellVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
