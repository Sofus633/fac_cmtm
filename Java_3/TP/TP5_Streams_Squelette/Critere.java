public sealed interface Critere
        permits Critere.Genre, Critere.Disponible, Critere.PagesAuPlus, Critere.Et {

    record Genre(String nom) implements Critere {}

    record Disponible() implements Critere {}

    record PagesAuPlus(int maximum) implements Critere {}

    record Et(Critere gauche, Critere droite) implements Critere {}
}
