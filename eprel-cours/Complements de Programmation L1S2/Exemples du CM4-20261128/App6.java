public class App6 {
    public static void main(String[] args) {
        int[] tab = { 3, 4, 5, 6 };

        System.out.println(sommeIt(tab));
        System.out.println(somme(tab));
    }

    // somme des éléments d'un tableau, version itérative
    public static int sommeIt(int[] tab) {
        int resultat = 0;
        for (int i = 0; i < tab.length; i++) {
            resultat = resultat + tab[i];
        }
        return resultat;
    }

    // somme des éléments d'un tableau, version récursive
    public static int sommeRec(int[] tab, int i) {
        int temp = 0;
        if (i < 0)
            return 0;
        else
            temp = tab[i] + sommeRec(tab, i - 1);
        return temp;
    }

    public static int somme(int[] tab) {
        return sommeRec(tab, tab.length - 1);
    }
}
