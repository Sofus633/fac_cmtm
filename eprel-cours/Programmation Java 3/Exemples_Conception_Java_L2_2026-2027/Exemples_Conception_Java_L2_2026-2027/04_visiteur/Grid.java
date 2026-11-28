final class Grid {
    private final Cell[][] cells = {
        {new Plain(), new Forest(), new Mountain()},
        {new Plain(), new PlainWithFood(), new Plain()}
    };

    int width() {
        return cells[0].length;
    }

    int height() {
        return cells.length;
    }

    boolean contains(Position position) {
        return position.x() >= 0 && position.x() < width()
            && position.y() >= 0 && position.y() < height();
    }

    Cell cellAt(Position position) {
        return cells[position.y()][position.x()];
    }
}
