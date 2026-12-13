void main() {
    var e = new Entrepot<String>();
    e.ajouterBoite(new Boite<>("Pommes", 2.5));
    e.ajouterBoite(new Boite<>("Pommes", 1.8));
    e.ajouterBoite(new Boite<>("Bananes", 3.0));

    IO.println("=== Entrepôt initial ===");
    IO.println(e);
    var groupes = e.regrouperParContenu();

    IO.println("=== Groupes par contenu ===");
    for (var contenu : groupes.keySet()) {
        IO.println(contenu + " : " + groupes.get(contenu));
    }

    IO.println("=== Groupes triés par poids ===");
    for (var contenu : groupes.keySet()) {
        var groupe = groupes.get(contenu);
        e.trierParPoids(groupe);
        IO.println(contenu + " : " + groupe);
    }
}
