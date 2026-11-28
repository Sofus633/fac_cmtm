public class App5 {
    public static void main(String[] args) {
        rec_f(1000);
    }

    // conjecture de collatz
    public static int f(int x) {
        if (x % 2 == 0) {
            return x / 2;
        } else {
            return 3 * x + 1;
        }
    }

    public static int rec_f(int x) {
        if (x == 1) {
            return 1;
        } else {
            return rec_f(f(x));
        }

    }
}
