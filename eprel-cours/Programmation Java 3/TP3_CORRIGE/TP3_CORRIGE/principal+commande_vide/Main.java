import java.util.ArrayList;
import java.util.List;

void main() {
    List<Commande> commandes = creerCommandes();
    verifierRecords(commandes.get(0));
    verifierCopie();
    comparerActions(commandes);
    verifierSelections(commandes);
    verifierRecherche(commandes.get(0));
    assembler(commandes);
    verifierProlongement(commandes);
}

List<Commande> creerCommandes() {
    Produit clavier = new Produit("Clavier", 50.0);
    Produit souris = new Produit("Souris", 30.0);
    Produit ecran = new Produit("Ecran", 200.0);
    Commande alice = new Commande("Alice", List.of(
        new LigneCommande(clavier, 2), new LigneCommande(souris, 1)));
    Commande bob = new Commande("Bob", List.of(new LigneCommande(ecran, 1)));
    Commande anna = new Commande("Anna", List.of(new LigneCommande(souris, 2)));
    return List.of(alice, bob, anna);
}

void verifierRecords(Commande alice) {
    IO.println("--- 1. Records ---");
    IO.println("Client : " + alice.client());
    IO.println("Montant de la ligne : " + alice.lignes().get(0).montant());
    IO.println("Total : " + alice.total());
    Produit a = new Produit("Clavier", 50.0);
    Produit b = new Produit("Clavier", 50.0);
    IO.println("equals : " + a.equals(b));
    IO.println("== : " + (a == b));
    IO.println("Total vide : " + new Commande("Chloe", List.of()).total());
}

void verifierCopie() {
    List<LigneCommande> lignes = new ArrayList<>();
    lignes.add(new LigneCommande(new Produit("Clavier", 50.0), 2));
    Commande commande = new Commande("Alice", lignes);
    lignes.add(new LigneCommande(new Produit("Souris", 30.0), 1));
    IO.println("Liste d'origine : " + lignes.size()); // 2
    IO.println("Lignes de la commande : " + commande.lignes().size()); // 1
}

void comparerActions(List<Commande> commandes) {
    IO.println("--- 2. Classe nommée ---");
    Traitements.pourChaque(commandes, new AffichageCommande());
    IO.println("--- Classe anonyme ---");
    ActionCommande anonyme = new ActionCommande() {
        @Override
        public void executer(Commande commande) {
            IO.println(commande.client() + " : " + commande.total());
        }
    };
    Traitements.pourChaque(commandes, anonyme);
    IO.println("--- Lambda ---");
    ActionCommande lambda = c -> IO.println(c.client() + " : " + c.total());
    Traitements.pourChaque(commandes, lambda);
    afficherNombreLignes(commandes);
}

void afficherNombreLignes(List<Commande> commandes) {
    IO.println("--- Nombre de lignes ---");
    Traitements.pourChaque(commandes,
        c -> IO.println(c.client() + " : " + c.lignes().size() + " lignes"));
}

void verifierSelections(List<Commande> commandes) {
    IO.println("--- 3. Total >= 100 ---");
    double seuil = 100.0;
    CritereCommande assezGrande = c -> c.total() >= seuil;
    afficher(Traitements.selectionner(commandes, assezGrande));
    // seuil = 150.0; // Interdit : la variable est capturée dans la lambda.
    IO.println("--- Client commençant par A ---");
    afficher(Traitements.selectionner(commandes, c -> c.client().startsWith("A")));
    IO.println("--- Au moins deux lignes ---");
    afficher(Traitements.selectionner(commandes, c -> c.lignes().size() >= 2));
    IO.println("--- Critère toujours faux ---");
    List<Commande> aucune = Traitements.selectionner(commandes, c -> false);
    IO.println("Taille : " + aucune.size());
    afficher(aucune); // Aucun appel de l'action sur une liste vide.
}

void afficher(List<Commande> commandes) {
    Traitements.pourChaque(commandes, this::afficherCommande);
}

void afficherCommande(Commande commande) {
    IO.println(commande.client() + " : " + commande.total());
}

String decrireTypes(RechercheLigne resultat) {
    return switch (resultat) {
        case LigneTrouvee t -> decrireLigne(t.ligne());
        case ProduitAbsent a -> "Produit absent : " + a.nom();
        case CommandeVide v -> "Commande vide : " + v.client();
    };
}

String decrire(RechercheLigne resultat) {
    return switch (resultat) {
        case LigneTrouvee(LigneCommande ligne) -> decrireLigne(ligne);
        case ProduitAbsent(String nom) -> "Produit absent : " + nom;
        case CommandeVide(String client) -> "Commande vide : " + client;
    };
}

String decrireLigne(LigneCommande ligne) {
    Produit produit = ligne.produit();
    return produit.nom() + " : " + ligne.quantite() + " x "
        + produit.prix() + " = " + ligne.montant();
}

void verifierRecherche(Commande alice) {
    IO.println("--- 4. Recherche ---");
    RechercheLigne trouvee = alice.rechercher("souris");
    IO.println(decrireTypes(trouvee));
    IO.println(decrire(trouvee)); // Même message, avec un motif de record.
    IO.println(decrire(alice.rechercher("Ecran")));
    IO.println(decrire(new Commande("Chloe", List.of()).rechercher("Souris")));
    Produit souris = new Produit("Souris", 30.0);
    Commande doublon = new Commande("Alice", List.of(
        new LigneCommande(souris, 1), new LigneCommande(souris, 3)));
    IO.println(decrire(doublon.rechercher("SOURIS"))); // Quantité 1.
}

void assembler(List<Commande> commandes) {
    IO.println("--- 5. Sélection et référence de méthode ---");
    List<Commande> retenues = Traitements.selectionner(commandes,
        c -> c.total() >= 100.0);
    Traitements.pourChaque(retenues, this::afficherCommande);
    IO.println("--- Recherche de Souris pour chaque client ---");
    Traitements.pourChaque(commandes, c -> IO.println(
        c.client() + " -> " + decrire(c.rechercher("Souris"))));
}

void verifierProlongement(List<Commande> commandes) {
    IO.println("--- 6. Prolongement ---");
    Commande chloe = new Commande("Chloe", List.of());
    IO.println(decrire(chloe.rechercher("Souris")));
    CritereCommande contientSouris = c -> switch (c.rechercher("Souris")) {
        case LigneTrouvee t -> true;
        case ProduitAbsent a -> false;
        case CommandeVide v -> false;
    };
    afficher(Traitements.selectionner(commandes, contientSouris));
}
