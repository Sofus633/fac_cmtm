public class AffichageCommande implements ActionCommande {
    @Override
    public void executer(Commande commande) {
        IO.println(commande.client() + " : " + commande.total());
    }
}
