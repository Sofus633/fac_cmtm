import java.util.Random;

public class AppSelection {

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

    public static void swap(int[] tab, int i, int j) {
        int mem = tab[i];
        tab[i] = tab[j];
        tab[j] = mem;
    }

    public static void triSelection(int[] tab) {
        int minIndex = 0;
        for (int i = 0; i < tab.length - 1; i++) {
            minIndex = i;
            for (int j = i + 1; j < tab.length; j++) {
                if (tab[j] < tab[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(tab, minIndex, i);
            }
        }
    }

    public static void main(String[] args) {

        long tStart;
        long tEnd;
        int[] tab;
        // int[] tab = { 6, 10, 7, 23, 11, 4, 12, 31, 19, 26 };
        for (int i = 0; i < 25; i++) {
            tab = random_tab((i + 1) * 2500);
            tStart = System.currentTimeMillis();
            triSelection(tab);
            tEnd = System.currentTimeMillis();
            System.out.println(tEnd - tStart);
        }
    }
}
