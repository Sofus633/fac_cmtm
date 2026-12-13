import java.util.*;

public class Main {
    public static void main(String[] args) {
        var capteurs = List.of(
                new CapteurTemperature("T1"),
                new CapteurHumidite("H1"),
                new CapteurLuminosite("L1")
        );

        var entrepot = new EntrepotCapteurs();

        for (var c : capteurs) {
            for (int i = 0; i < 5; i++)
                entrepot.ajouterMesure(new Mesure<>(c.id(), c.lireValeur()));
            System.out.println(c);
            if (c instanceof Rechargeable r) r.recharger();
        }

        System.out.println("\n" + entrepot);

        capteurs.forEach(c -> {
            var moy = entrepot.getMoyenne(c.id());
            var max = entrepot.getMax(c.id());
            System.out.println("Moyenne pour %s : %.1f".formatted(c.id(), moy));
            System.out.println("Mesure max pour %s : %s".formatted(c.id(), max));
        });
    }
}
