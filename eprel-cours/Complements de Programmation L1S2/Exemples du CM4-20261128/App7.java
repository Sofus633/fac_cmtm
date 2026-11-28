public class App7 {
    public static void main(String[] args) {
        int[] tab = { 3, 11, 5, 6 };

        System.out.println(maxIt(tab));
        System.out.println(max(tab));
    }

    // max d'un tableau d'entiers positifs, version itérative
    public static int maxIt(int[] tab) {
        int resultat = 0;
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] > resultat)
                resultat = tab[i];
        }
        return resultat;
    }

    // max d'un tableau d'entiers positifs, version récursive
    public static int maxRec(int[] tab, int i) {
        if (i < 0)
            return 0;
        else {
            int maxTemp = maxRec(tab, i - 1);
            if (maxTemp < tab[i])
                return tab[i];
            else
                return maxTemp;
        }
    }

    public static int max(int[] tab) {
        return maxRec(tab, tab.length - 1);
    }
}
