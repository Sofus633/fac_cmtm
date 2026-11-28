void main() {
    var m = new Magasin();
    m.ajouterProduit(new Produit("Pommes", 2.5, 10));
    m.ajouterProduit(new Produit("Bananes", 1.8, 20));
    m.ajouterProduit(new Produit("Pêches", 3.2, 15));

    IO.println("=== Liste initiale ===");
    IO.println(m);

    m.trierParNom();
    IO.println("=== Tri par nom ===");
    IO.println(m);

    m.trierParPrix();
    IO.println("=== Tri par prix ===");
    IO.println(m);

    m.trierParStock();
    IO.println("=== Tri par stock (décroissant) ===");
    IO.println(m);

    IO.println("=== Produit le plus cher ===");
    IO.println(Utils.max(m.getProduits()));
    IO.println("=== Produit le moins cher ===");
    IO.println(Utils.min(m.getProduits()));
}
