public class App {
    public static boolean palindrome(String s) {
        if (s.length() == 1 || s.length() == 0) {
            return true;
        }
        if (s.charAt(0) == s.charAt(s.length() - 1)) {
            return palindrome(s.substring(1, s.length() - 1));
        } else {
            return false;
        }
    }

    public static String verlan(String s) {
        String res = "";
        if (s.length() > 0) {
            res = s.charAt(s.length() - 1) + verlan(s.substring(0, s.length() - 1));
        }
        return res;
    }

    public static String verlan2(String s) {
        String res = "";
        if (s.length() > 0) {
            res = verlan2(s.substring(1, s.length())) + s.charAt(0);
        }
        return res;
    }

    public static int pgcd(int a, int b) {
        if ((a % b) == 0) {
            return b;
        } else {
            return pgcd(b, a % b);
        }
    }

}