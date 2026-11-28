final class RenderVisitor implements CellVisitor<Character> {

    @Override
    public Character visit(Plain cell) {
        return '.';
    }

    @Override
    public Character visit(Forest cell) {
        return 'F';
    }

    @Override
    public Character visit(Mountain cell) {
        return '^';
    }

    @Override
    public Character visit(PlainWithFood cell) {
        return '+';
    }
}
