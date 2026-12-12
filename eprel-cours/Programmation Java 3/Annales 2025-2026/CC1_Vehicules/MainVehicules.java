import java.util.List;

public class MainVehicules {
    public static void main(String[] args) {
        var parc = new ParcVehicules();
        var v1 = new Voiture("V1", "Tesla", 120.0);
        var v2 = new Drone("D1", "DJI", 80.0);
        var v3 = new Camion("C1", "MAN", 90.0);
        parc.ajouter(v1); parc.ajouter(v2); parc.ajouter(v3);

        v1.deplacer(); v2.deplacer(); v3.deplacer();
        v1.charger(150); v3.charger(1200); v3.decharger();

        List<EvenementDeplacement<? extends Vehicule>> evenements = List.of(
            new EvenementDeplacement<>(v1, 12.5),
            new EvenementDeplacement<>(v2, 7.0)
        );

        evenements.forEach(System.out::println);
        parc.executerEvenements(evenements);
        System.out.println("État final du parc :");
        parc.afficherTous();
    }
}
