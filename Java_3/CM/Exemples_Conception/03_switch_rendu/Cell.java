sealed interface Cell
    permits Plain, Forest, Mountain, PlainWithFood {
    void action(Player player);
}
