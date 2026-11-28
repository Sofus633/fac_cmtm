interface CellVisitor<R> {
    R visit(Plain cell);
    R visit(Forest cell);
    R visit(Mountain cell);
    R visit(PlainWithFood cell);
}
