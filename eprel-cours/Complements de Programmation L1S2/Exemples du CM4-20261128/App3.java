public class App3 {
    public static void main(String[] args) {
        System.out.println(mult(4, 3));
        System.out.println(power(3, 4));
        System.out.println(tower(2, 3));

    }

    // multiplication de m par n
    public static int mult(int m, int n) {
        if (n <= 0)
            return 0;
        else
            return m + mult(m, n - 1);
    }

    // calcul de m^n
    public static int power(int m, int n) {
        if (n <= 0)
            return 1;
        else
            return mult(m, power(m, n - 1));
    }

    // calcul de m^(m^(m...))
    public static int tower(int m, int n) {
        if (n <= 0)
            return 1;
        else
            return power(m, tower(m, n - 1));
    }
}
