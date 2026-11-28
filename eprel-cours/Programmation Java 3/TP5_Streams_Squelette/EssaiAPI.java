import java.util.List;

void main() {
    var catalogue = new Catalogue(List.of(
        new Livre("Dune", "SF", 412, true),
        new Livre("Fondation", "SF", 255, false),
        new Livre("Solaris", "SF", 220, true),
        new Livre("Le Hobbit", "Fantasy", 310, true),
        new Livre("Le Nom du vent", "Fantasy", 662, false),
        new Livre("Fahrenheit 451", "Dystopie", 192, true),
        new Livre("1984", "Dystopie", 328, true),
        new Livre("Coraline", "Fantasy", 192, true)
    ));

    var sf = new Critere.Genre("SF");
    var disponible = new Critere.Disponible();
    var sfDisponible = new Critere.Et(sf, disponible);
    var courts = new Critere.Et(disponible, new Critere.PagesAuPlus(310));
    var tresCourts = new Critere.Et(courts, new Critere.PagesAuPlus(192));

    var demandes = List.of(
        new Demande.Lister(sfDisponible, 2),
        new Demande.Compter(sf),
        new Demande.Bilan(courts),
        new Demande.Lister(sfDisponible, 0),
        new Demande.Bilan(new Critere.Genre("Polar")),
        new Demande.Lister(tresCourts, 2)
    );

    for (var demande : demandes) {
        IO.println(formater(catalogue.traiter(demande)));
    }
}

String formater(Reponse reponse) {
    // TODO 4 : retourner le texte correspondant avec un switch exhaustif.
    throw new UnsupportedOperationException("Formatage à implémenter");
}
