public class App4 {
    public static void main(String[] args) {

        System.out.println(toto(2));
    }

    // toto appelle nana
    public static int toto(int n) {
        if (n <= 0)
            return 0;
        else
            return n + 2 * nana(n - 1);
    }

    // nana appelle toto
    public static int nana(int n) {
        if (n <= 0)
            return 1;
        else
            return 3 + toto(n);
    }
}
