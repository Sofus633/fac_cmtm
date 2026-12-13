final class PlainWithFood implements Cell {
    @Override
    public void action(Player player) {
        player.addEnergy(3);
    }

    @Override
    public <R> R accept(CellVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
