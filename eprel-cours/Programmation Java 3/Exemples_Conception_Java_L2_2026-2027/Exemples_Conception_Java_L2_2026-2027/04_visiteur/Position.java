record Position(int x, int y) {
    Position next(Direction direction) {
        return new Position(x + direction.dx(), y + direction.dy());
    }
}
