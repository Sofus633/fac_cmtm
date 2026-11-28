public class Nombre {
    String nombre;
    Nombre suivant;
    int val;

    public Nombre(String nombre) {
        this.nombre = nombre;
    }

    public static void afficheNombres(Nombre n) {
        System.out.println(n.nombre);
        while (n.suivant != null) {
            n = n.suivant;
            System.out.println(n.nombre);
        }
    }

    public static void afficheNombresRec(Nombre n) {
        if (n != null) {
            System.out.println(n.nombre);
            afficheNombresRec(n.suivant);
        }
    }

    public static void afficheNombresRec2(Nombre n) {
        System.out.println(n.nombre);
        if (n.suivant != null) {
            afficheNombresRec2(n.suivant);
        }
    }

    public static int sommeNombres(Nombre n) {
        int s = 0;
        s += n.val;
        while (n.suivant != null) {
            n = n.suivant;
            s += n.val;
        }
        return s;
    }

    public static int sommeNombresRec(Nombre n) {
        if (n != null) {
            return n.val + sommeNombresRec(n.suivant);
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Nombre x1 = new Nombre("un");
        x1.val = 1;
        Nombre x2 = new Nombre("deux");
        x2.val = 2;
        x1.suivant = x2;
        Nombre x3 = new Nombre("trois");
        x3.val = 3;

        x2.suivant = x3;
        afficheNombres(x1);
        afficheNombresRec(x1);
        System.out.println(sommeNombres(x1));
        System.out.println(sommeNombresRec(x1));

    }
}
