import java.util.ArrayList;

public class AppList {
    public static void main(String[] args) {
        ArrayList<String> ls = new ArrayList<String>();
        ls.add("Toto");
        ls.add("Titi");
        System.out.println(ls);
        // int[] tb = new int[] { 3, 19, 22 };
        // for (int i : tb) {
        // System.out.println(i);
        // }
        for (String s : ls) {
            System.out.println(s);
        }

        for (int i = 0; i < 10; i++) {
            ls.add("element " + i);
        }
        System.out.println(ls);

        System.out.println(ls.get(3));

        ArrayList<String> ls2 = new ArrayList<String>();
        ls2.add("bonjour");
        ls2.add("bonjour");
        ls2.add("bonjour");

        ls.addAll(ls2);
        System.out.println(ls);
        ls.remove(1);
        System.out.println(ls);
        ls.remove("Toto");
        System.out.println(ls);

        ArrayList<Integer> ls3 = new ArrayList<Integer>();
        ls3.add(3);
        ls3.add(12);
        System.out.println(ls3);

    }
}
