import java.util.List;

public sealed interface Reponse
        permits Reponse.Titres, Reponse.Nombre, Reponse.Statistiques {

    record Titres(List<String> titres) implements Reponse {}

    record Nombre(long valeur) implements Reponse {}

    record Statistiques(long nombre, long totalPages) implements Reponse {}
}
