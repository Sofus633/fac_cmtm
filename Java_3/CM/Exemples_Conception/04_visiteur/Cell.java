sealed interface Cell
    permits Plain, Forest, Mountain, PlainWithFood {
    void action(Player player);
    <R> R accept(CellVisitor<R> visitor);
}
