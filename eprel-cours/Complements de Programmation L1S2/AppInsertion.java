import java.util.Random;

public class AppInsertion {

    public static void afficheTab(int[] tab) {
        String s = "[";
        for (int i = 0; i < tab.length - 1; i++) {
            s += tab[i] + ",";
        }
        s += tab[tab.length - 1] + "]";
        System.out.println(s);
    }

    public static int[] random_tab(int n) {
        int[] tab = new int[n];
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            tab[i] = r.nextInt(10000000);
        }
        return tab;
    }

    // tri insertion en place, insertion de droite à gauche
    public static void triInsertion(int[] tab) {
        int e = 0;
        int j = 0;
        for (int i = 1; i < tab.length; i++) {
            e = tab[i];
            j = i;
            while ((j > 0) && (tab[j - 1] > e)) {
                tab[j] = tab[j - 1];
                j--;
            }
            tab[j] = e;
        }
    }

    // tri insertion de base, insertion de gauche à droite
    public static void triInsertionGD(int[] tab) {
        int e = 0;
        int j = 0;
        for (int i = 1; i < tab.length; i++) {
            e = tab[i];
            j = 0;
            while ((j < i) && (tab[j] < e)) {
                j++;
            }
            for (int k = i - 1; k >= j; k--) {
                tab[k + 1] = tab[k];
            }
            tab[j] = e;
        }
    }

    // tri insertion avec fonction decale
    public static void decale(int[] tab, int debut, int fin) {
        for (int i = fin - 1; i >= debut; i--) {
            tab[i + 1] = tab[i];
        }
    }

    public static void triInsertionDecale(int[] tab) {
        int ind;
        int e;
        for (int i = 1; i < tab.length; i++) {
            ind = i;
            e = tab[i];
            while (ind > 0 && (tab[ind - 1] > e)) {
                ind--;
            }
            if (ind < i) {
                decale(tab, ind, i);
            }
            tab[ind] = e;
        }
    }

    // tri insertion avec fonction insertion de gauche à droite dans un tableau trié
    public static void ajoute(int[] tab, int positionMax, int e) {
        int pos = 0;
        while (pos < positionMax && tab[pos] < e) {
            pos++;
        }
        decale(tab, pos, positionMax);
        tab[pos] = e;
    }

    public static void triInsertionAjoute(int[] tab) {
        for (int i = 1; i < tab.length; i++) {
            ajoute(tab, i, tab[i]);
        }
    }

    // tri insertion avec recherche position par dichotomie
    public static int recherchePosDicho(int[] tab, int e, int min, int max) {
        if (max == min + 1) {
            if (e <= tab[min]) {
                return min;
            } else
                return max;
        }
        int milieu = (min + max) / 2;
        if (e == tab[milieu]) {
            return milieu;
        } else if (e < tab[milieu]) {
            return recherchePosDicho(tab, e, min, milieu);
        } else {
            return recherchePosDicho(tab, e, milieu, max);
        }
    }

    public static void ajouteDicho(int[] tab, int positionMax, int e) {
        int pos = recherchePosDicho(tab, e, 0, positionMax);
        decale(tab, pos, positionMax);
        tab[pos] = e;
    }

    public static void triInsertionDicho(int[] tab) {
        for (int i = 1; i < tab.length; i++) {
            ajouteDicho(tab, i, tab[i]);
        }
    }

    public static void main(String[] args) {

        long tStart;
        long tEnd;
        int[] tab;
        // int[] tab = { 6, 10, 7, 23, 11, 4, 12, 31, 19, 26 };
        for (int i = 0; i < 25; i++) {
            tab = random_tab((i + 1) * 500000);
            tStart = System.currentTimeMillis();
            triInsertion(tab);
            tEnd = System.currentTimeMillis();
            System.out.println(tEnd - tStart);
        }
    }
}
