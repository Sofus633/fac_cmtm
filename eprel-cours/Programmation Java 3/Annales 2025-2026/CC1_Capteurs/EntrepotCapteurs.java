import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

class EntrepotCapteurs {
    private final Map<String, List<Mesure<? extends Number>>> mesuresParCapteur = new HashMap<>();

    void ajouterMesure(Mesure<? extends Number> m) {
        mesuresParCapteur.computeIfAbsent(m.capteurId(), k -> new ArrayList<>()).add(m);
    }

    List<Mesure<? extends Number>> getMesures(String id) {
        return mesuresParCapteur.getOrDefault(id, List.of());
    }

    Double getMoyenne(String id) {
        var mesures = getMesures(id);
        return mesures.isEmpty() ? null :
                mesures.stream().mapToDouble(m -> m.valeur().doubleValue()).average().orElse(0);
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    Mesure<? extends Number> getMax(String id) {
        return getMesures(id).stream().max((a, b) -> a.compareTo((Mesure)b)).orElse(null);
    }

    @Override
    public String toString() {
        return mesuresParCapteur.entrySet().stream()
                .map(e -> "%s → %d mesures".formatted(e.getKey(), e.getValue().size()))
                .reduce((a,b) -> a + " ; " + b)
                .map(s -> "[Entrepot] " + s)
                .orElse("[Entrepot] vide");
    }
}
