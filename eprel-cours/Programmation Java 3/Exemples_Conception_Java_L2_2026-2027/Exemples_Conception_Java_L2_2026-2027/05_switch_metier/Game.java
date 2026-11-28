final class Game {
    private final Grid grid = new Grid();
    private final Player player = new Player(new Position(0, 0), 10);

    boolean movePlayer(Direction direction) {
        var target = player.position().next(direction);
        if (!grid.contains(target)) {
            return false;
        }

        Cell cell = grid.cellAt(target);
        player.setPosition(target);
        applyEffect(cell);
        return true;
    }

    int width() {
        return grid.width();
    }

    int height() {
        return grid.height();
    }

    Cell cellAt(Position position) {
        return grid.cellAt(position);
    }

    Position playerPosition() {
        return player.position();
    }

    int playerEnergy() {
        return player.energy();
    }

    private void applyEffect(Cell cell) {
        switch (cell) {
            case Plain p         -> { }
            case Forest f        -> player.removeEnergy(2);
            case Mountain m      -> player.removeEnergy(3);
            case PlainWithFood b -> player.addEnergy(3);
        }
    }
}
