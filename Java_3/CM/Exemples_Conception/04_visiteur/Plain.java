final class Plain implements Cell {
    @Override
    public void action(Player player) { }

    @Override
    public <R> R accept(CellVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
