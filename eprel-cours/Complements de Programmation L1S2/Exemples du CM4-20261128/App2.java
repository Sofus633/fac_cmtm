public class App2 {
    public static void main(String[] args) {
        System.out.println(factorielleIt(4));
        System.out.println(factorielleRec(4));
        System.out.println(factorielleRec2(4));

    }

    // factorielle, version itérative
    public static int factorielleIt(int n) {
        int cpt = 2;
        int res = 1;
        while (cpt <= n) {
            res = res * (cpt);
            cpt++;
        }
        return res;
    }

    // factorielle, version récursive
    public static int factorielleRec(int n) {
        int temp = 1;
        if (n > 0)
            temp = n * factorielleRec(n - 1);
        return temp;
    }

    // factorielle, version récursive plus compacte
    public static int factorielleRec2(int n) {
        if (n <= 0) {
            return 1;
        }
        return n * factorielleRec2(n - 1);
    }

}
