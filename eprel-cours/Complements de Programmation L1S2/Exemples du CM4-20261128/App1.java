public class App1 {
    public static void main(String[] args) {
        int x = 3;
        int y = toto(x);
        System.out.println(y);
    }

    public static int toto(int x) {
        int tp = 0;
        if (x > 0) {
            tp = x + toto(x - 1);
        }
        return tp;
    }
}
