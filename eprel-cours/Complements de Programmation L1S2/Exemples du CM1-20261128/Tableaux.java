public class Tableaux {
    public static void afficheTableau(int[] tab) {
        for (int i = 0; i < tab.length; i++) {
            IO.println(tab[i]);
        }
    }

    public static void swap(int[] tab, int i, int j) {
        int temp = tab[j];
        tab[j] = tab[i];
        tab[i] = temp;
    }

    public static void afficheDebut(int[] tab) {
        IO.println(tab[0]);
    }

    public static void afficheDebut(int[] tab, int debut) {
        if (debut < tab.length) {
            for (int i = 0; i < debut; i++) {
                IO.println(tab[i]);
            }
        } else {
            IO.println("debut trop grand");
        }
    }

}
