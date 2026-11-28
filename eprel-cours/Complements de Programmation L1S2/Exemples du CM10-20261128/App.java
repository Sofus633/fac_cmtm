import java.util.Dictionary;
import java.util.Hashtable;

public class App {

    public static String getAfterS(String c, String s) {
        Channel ch = new Channel(c);
        String res = "";
        while (!res.equals(s)) {
            res = ch.getNext();
        }
        res = ch.getNext();
        return res;
    }

    public static void main(String[] args) {
        // Channel ch = new Channel("toto");
        // String s = "";
        // ch.send("Bonjour");
        // ch.send("Bonjour2");

        // s = ch.getNext();
        // System.out.println(s);
        // s = ch.getNext();
        // System.out.println(s);

        // while (!s.equals("depart")) {
        // s = ch.getNext();
        // }

        // System.out.println(getAfterS("toto", "pippo3"));

        Hashtable<Character, Integer> d = new Hashtable<Character, Integer>();
        d.put('a', 2);
        d.put('b', 4);
        d.put('a', 3);
        System.out.println(d);
        System.out.println(d.get('b'));
        System.out.println(d.containsKey('b'));
        System.out.println(d.contains(4));
    }
}
