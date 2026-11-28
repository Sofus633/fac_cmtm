void main() {
    var game = new Game();
    var renderer = new AsciiRenderer();

    IO.println("Départ");
    show(game, renderer);

    for (var direction : new Direction[] {
            Direction.NORTH, Direction.EAST, Direction.SOUTH,
            Direction.NORTH, Direction.EAST}) {
        boolean moved = game.movePlayer(direction);
        IO.println(direction + (moved ? " : accepté" : " : refusé"));
        show(game, renderer);
    }
}

void show(Game game, AsciiRenderer renderer) {
    IO.print(renderer.render(game));
    IO.println("Énergie : " + game.playerEnergy());
    IO.println();
}
