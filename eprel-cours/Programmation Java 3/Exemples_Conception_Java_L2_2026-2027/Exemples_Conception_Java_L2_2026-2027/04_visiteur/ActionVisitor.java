// Variante métier : ce visiteur calcule un delta sans modifier le joueur.
final class ActionVisitor implements CellVisitor<Integer> {

    @Override
    public Integer visit(Plain cell) {
        return 0;
    }

    @Override
    public Integer visit(Forest cell) {
        return -2;
    }

    @Override
    public Integer visit(Mountain cell) {
        return -3;
    }

    @Override
    public Integer visit(PlainWithFood cell) {
        return 3;
    }
}
