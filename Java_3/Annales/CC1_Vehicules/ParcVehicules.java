import java.util.*;

class ParcVehicules {
    private final List<Vehicule> vehicules = new ArrayList<>();

    void ajouter(Vehicule v) { vehicules.add(v); }
    void supprimer(String id) { vehicules.removeIf(v -> v.id().equals(id)); }

    Vehicule getVehicule(String id) {
        return vehicules.stream().filter(v -> v.id().equals(id)).findFirst().orElse(null);
    }

    void afficherTous() { vehicules.forEach(System.out::println); }

    void executerEvenements(List<EvenementDeplacement<? extends Vehicule>> evenements) {
        evenements.forEach(ev -> ev.vehicule().deplacer());
    }
}
