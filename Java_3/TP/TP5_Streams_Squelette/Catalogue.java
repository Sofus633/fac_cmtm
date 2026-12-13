import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public final class Catalogue {
    private final List<Livre> livres;

    public Catalogue(List<Livre> livres) {
        this.livres = List.copyOf(livres);
    }

    private boolean correspond(Livre livre, Critere critere) {
        return switch (critere) {
            case Critere.Genre(var nom) -> livre.genre().equals(nom);
            // TODO 1 : traiter Disponible, PagesAuPlus et Et.
            default -> throw new UnsupportedOperationException("Critère à implémenter");
        };
    }

    private Stream<Livre> selection(Critere critere) {
        // TODO 2 : construire un nouveau stream et le filtrer.
        throw new UnsupportedOperationException("Sélection à implémenter");
    }

    public Reponse traiter(Demande demande) {
        // TODO 2 et 3 : écrire le switch exhaustif sur les demandes.
        throw new UnsupportedOperationException("Demande à implémenter");
    }
}
