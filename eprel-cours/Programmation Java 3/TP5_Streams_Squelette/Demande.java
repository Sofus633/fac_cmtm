public sealed interface Demande
        permits Demande.Lister, Demande.Compter, Demande.Bilan {

    record Lister(Critere critere, int limite) implements Demande {
        public Lister {
            if (limite < 0) {
                throw new IllegalArgumentException("La limite doit être positive ou nulle.");
            }
        }
    }

    record Compter(Critere critere) implements Demande {}

    record Bilan(Critere critere) implements Demande {}
}
