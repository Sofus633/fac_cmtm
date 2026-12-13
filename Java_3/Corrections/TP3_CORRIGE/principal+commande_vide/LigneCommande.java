public record LigneCommande(Produit produit, int quantite) {
    public double montant() {
        return produit.prix() * quantite;
    }
}
