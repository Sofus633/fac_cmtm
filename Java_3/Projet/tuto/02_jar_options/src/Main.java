import com.google.gson.Gson;
import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2 || (!args[1].equals("--info") && !args[1].equals("--json"))) {
            System.err.println("Utilisation : java -jar demo.jar niveau.json --info|--json");
            System.exit(2);
        }
        try {
            var niveau = ChargeurNiveau.charger(Path.of(args[0]));
            switch (args[1]) {
                case "--info" -> afficherInfos(niveau);
                case "--json" -> afficherResumeJson(niveau);
                default -> throw new IllegalStateException("Option non geree");
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Erreur : " + e.getMessage());
            System.exit(1);
        }
    }

    private static void afficherInfos(NiveauData niveau) {
        System.out.println("Niveau : " + niveau.nom());
        System.out.println("Lignes : " + niveau.grille().size());
        System.out.println("Colonnes : " + niveau.grille().get(0).length());
    }

    private static void afficherResumeJson(NiveauData niveau) {
        var resume = new Resume(niveau.nom(), niveau.grille().size(),
                niveau.grille().get(0).length());
        System.out.println(new Gson().toJson(resume));
    }

    private record Resume(String nom, int lignes, int colonnes) { }
}
