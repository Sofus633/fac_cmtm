import java.util.List;

class UtilsMesures {
    public static Double moyenne(List<Mesure<? extends Number>> mesures) {
        return mesures.isEmpty() ? null :
                mesures.stream().mapToDouble(m -> m.valeur().doubleValue()).average().orElse(0);
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static Mesure<? extends Number> maxValeur(List<Mesure<? extends Number>> mesures) {
        return mesures.stream().max((a,b) -> a.compareTo((Mesure)b)).orElse(null);
    }
}
