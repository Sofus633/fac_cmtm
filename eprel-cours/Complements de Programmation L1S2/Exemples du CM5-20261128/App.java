public class App {
    public static void main(String[] args) {
        int[] tab = { 1, 5, 3, 4, 2 };
        int[] tab2 = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        afficheNombreDecroissant(5);
        afficheNombreCroissant(5);
        ligne(5);
        triangle(5);
        System.out.println(trouvex(tab, 1, 5));

        int[] tab3 = { 1, 5, 9, 16, 44, 55, 98 };
        System.out.println(trouveTrie(tab3, 16));

    }

    public static void afficheNombreDecroissant(int n) {
        if (n > 0) {
            System.out.println(n);
            afficheNombreDecroissant(n - 1);
        }
    }

    public static void afficheNombreCroissant(int n) {
        if (n == 0) {
        } else {
            afficheNombreCroissant(n - 1);
            System.out.println(n);
        }

    }

    public static void afficheTab(int[] tab) {
        String s = "[";
        for (int i = 0; i < tab.length - 1; i++) {
            s = s + tab[i] + ",";
        }
        s = s + tab[tab.length - 1] + "]";
        System.out.println(s);
    }

    public static void ligne(int n) {
        if (n > 0) {
            System.out.print("*");
            ligne(n - 1);
        } else {
            System.out.println();
        }
    }

    public static void triangle(int n) {
        if (n > 0) {
            triangle(n - 1);
            ligne(n);
        }
    }

    public static void drapeau(int n, int a) {
        if (n < a) {
            ligne(n);
            drapeau(n + 1, a);
            ligne(n);
        }
    }

    public static Boolean trouvex(int[] tab, int x, int j) {
        if (j == 0) {
            return false;
        }
        if (tab[j - 1] == x) {
            return true;
        } else {
            return trouvex(tab, x, j - 1);
        }
    }

    public static Boolean adjacent(int[] tab, int j) {
        if (j == 1) {
            return tab[j] == tab[j - 1];
        }
        if (tab[j - 1] == tab[j - 2]) {
            return true;
        } else {
            return adjacent(tab, j - 1);
        }
    }

    public static Boolean palindrome(int[] tab, int i, int j) {
        if (i > j) {
            return true;
        }
        if (tab[i] != tab[j - 1]) {
            return false;
        } else {
            return palindrome(tab, i + 1, j - 1);
        }
    }

    public static void renverse(int[] tab, int i, int j) {
        int mem;
        if (i < j) {
            mem = tab[i];
            tab[i] = tab[j - 1];
            tab[j - 1] = mem;
            renverse(tab, i + 1, j - 1);
        }
    }

    public static boolean trouveTrie(int[] tab, int x) {
        return trouveTrieRec(tab, x, 0, tab.length - 1);
    }

    public static boolean trouveTrieRec(int[] tab, int x, int i, int j) {
        int milieu = (i + j) / 2;
        if (i == j) {
            return false;
        }
        if (i + 1 == j) {
            return tab[i] == x;
        } else {
            if (x < tab[milieu]) {
                return trouveTrieRec(tab, x, i, milieu);
            } else {
                return trouveTrieRec(tab, x, milieu, j);
            }
        }
    }
}