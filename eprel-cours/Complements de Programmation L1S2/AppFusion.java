import java.util.Random;

public class AppFusion {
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

    // Tri fusion
    public static void triFusion(int[] tab, int i, int j) {
        int milieu = (i + j) / 2;
        if (j > i + 1) {
            triFusion(tab, i, milieu);
            triFusion(tab, milieu, j);
            fusion(tab, i, milieu, j);
        }
    }

    // Fusion
    public static void fusion(int[] tab, int i, int milieu, int j) {
        int[] tabFusionne = new int[j - i];
        int curseurG = i;
        int curseurD = milieu;
        for (int h = 0; h < j - i; h++) {
            if (curseurG == milieu) {
                tabFusionne[h] = tab[curseurD];
                curseurD++;
            } else if (curseurD == j) {
                tabFusionne[h] = tab[curseurG];
                curseurG++;
            } else if (tab[curseurD] < tab[curseurG]) {
                tabFusionne[h] = tab[curseurD];
                curseurD++;
            } else {
                tabFusionne[h] = tab[curseurG];
                curseurG++;
            }
        }
        for (int h = 0; h < j - i; h++) {
            tab[i + h] = tabFusionne[h];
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
            triFusion(tab, 0, tab.length);
            tEnd = System.currentTimeMillis();
            System.out.println(tEnd - tStart);
        }
    }
}
