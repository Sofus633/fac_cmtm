import java.util.ArrayList;
import java.util.List;

public class Traitements {
    public static void pourChaque(List<Commande> commandes,
                                 ActionCommande action) {
        for (Commande commande : commandes) {
            action.executer(commande);
        }
    }

    public static List<Commande> selectionner(List<Commande> commandes,
                                              CritereCommande critere) {
        List<Commande> resultat = new ArrayList<>();
        for (Commande commande : commandes) {
            if (critere.tester(commande)) {
                resultat.add(commande);
            }
        }
        return resultat;
    }
}
