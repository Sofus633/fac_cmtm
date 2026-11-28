public class Toto {

    int x;

    // une méthode statique :
    public static int f(int x) {
        x = x + 1;
        return x;
    }

    // une méthode d'instance
    public int g(int y) {
        y = y + 1;
        return y;
    }

    public int test(int x) {
        x = x + x; // c'est quel x ? Le champ ou l'argument ?
        // réponse : c'est le dernier x qu'on a croisé, donc l'argument
        return x;
    }

    public int test2(int x) {
        // quand le champ et l'argument ont le même nom
        // on peut différencier le champ de l'argument avec le mot clé this
        // ici:
        // x est l'argument
        // this.x est le champ
        return x + this.x;
        // ㅤㅤㅤ|ㅤㅤㅤㅤ|
        // ㅤㅤㅤvㅤㅤㅤㅤv
        // argument ㅤchamp
    }

}
