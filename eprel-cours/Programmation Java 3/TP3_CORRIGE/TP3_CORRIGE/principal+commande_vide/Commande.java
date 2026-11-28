import java.util.List;

public record Commande(String client, List<LigneCommande> lignes) {
    public Commande {
        // Les changements de la liste d'origine ne toucheront pas la commande.
        lignes = List.copyOf(lignes);
    }

    public double total() {
        double total = 0.0;
        for (LigneCommande ligne : lignes) {
            total += ligne.montant();
        }
        return total;
    }

    public RechercheLigne rechercher(String nom) {
        if (lignes.isEmpty()) {
            return new CommandeVide(client);
        }
        for (LigneCommande ligne : lignes) {
            if (ligne.produit().nom().equalsIgnoreCase(nom)) {
                return new LigneTrouvee(ligne); // On garde la première occurrence.
            }
        }
        return new ProduitAbsent(nom);
    }
}
