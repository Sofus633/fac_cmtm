final class AsciiRenderer {
    String render(Game game) {
        var view = new StringBuilder();
        var player = game.playerPosition();

        for (int y = 0; y < game.height(); y++) {
            for (int x = 0; x < game.width(); x++) {
                var position = new Position(x, y);
                Cell cell = game.cellAt(position);
                view.append(position.equals(player) ? '@' : symbol(cell));
            }
            view.append('\n');
        }
        return view.toString();
    }

    char symbol(Cell cell) {
        return switch (cell) {
            case Plain p         -> '.';
            case Forest f        -> 'F';
            case Mountain m      -> '^';
            case PlainWithFood b -> '+';
        };
    }
}
