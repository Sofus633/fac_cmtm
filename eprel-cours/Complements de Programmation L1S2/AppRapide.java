import java.util.Random;

public class AppRapide {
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

    public static void triRapide(int[] tab, int debut, int fin) {
        if (debut < fin) {
            int pivotIndex = partition(tab, debut, fin);
            triRapide(tab, debut, pivotIndex - 1);
            triRapide(tab, pivotIndex + 1, fin);
        }
    }

    private static int partition(int[] tab, int debut, int fin) {
        int pivot = tab[fin];
        int i = debut - 1;
        for (int j = debut; j < fin; j++) {
            if (tab[j] < pivot) {
                i++;
                swap(tab, i, j);
            }
        }
        swap(tab, i + 1, fin);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {

        long tStart;
        long tEnd;
        // int[] tab;
        int[] tab = { 6, 10, 7, 23, 11, 4, 12, 31, 19, 26 };
        triRapide(tab, 0, tab.length - 1);
        afficheTab(tab);
        // for (int i = 0; i < 25; i++) {
        // tab = random_tab((i + 1) * 500000);
        // tStart = System.currentTimeMillis();
        // triRapide(tab, 0, tab.length - 1);
        // tEnd = System.currentTimeMillis();
        // System.out.println(tEnd - tStart);
        // }

    }
}