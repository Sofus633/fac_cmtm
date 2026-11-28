import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Utilisation : Main chemin/vers/niveau.json");
            System.exit(2);
        }
        try {
            var niveau = ChargeurNiveau.charger(Path.of(args[0]));
            System.out.println("Nom : " + niveau.nom());
            System.out.println("Energie maximale : " + niveau.energieMax());
            System.out.println("Grille :");
            for (var ligne : niveau.grille()) {
                System.out.println(ligne);
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Erreur : " + e.getMessage());
            System.exit(1);
        }
    }
}
