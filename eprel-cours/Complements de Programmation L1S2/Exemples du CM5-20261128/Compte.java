public class Compte {
    int solde;
    String nom;
    Compte[] beneficiaires;

    public Compte(int solde, String nom) {
        this.solde = solde;
        this.nom = nom;
    }

    public static void afficheBeneficiaires(Compte c) {
        for (int i = 0; i < c.beneficiaires.length; i++) {
            System.out.println(c.beneficiaires[i].nom);
        }
    }

    public static void afficheChaineBeneficiaires(Compte c) {
        if (c.beneficiaires != null) {
            for (int i = 0; i < c.beneficiaires.length; i++) {
                System.out.println(c.beneficiaires[i].nom);
                afficheChaineBeneficiaires(c.beneficiaires[i]);
            }
        }
    }

    public static int sommeChaineBeneficiaires(Compte c) {
        int res = 0;
        res += c.solde;
        if (c.beneficiaires != null) {
            for (int i = 0; i < c.beneficiaires.length; i++) {
                res = res + sommeChaineBeneficiaires(c.beneficiaires[i]);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Compte c1 = new Compte(1000, "Jean");
        Compte c2 = new Compte(2000, "Marcel");
        Compte c3 = new Compte(3000, "Robert");
        Compte c4 = new Compte(4000, "Alex");
        Compte c5 = new Compte(5000, "Thomas");
        Compte c6 = new Compte(5000, "Kevin");
        Compte c7 = new Compte(3000, "Mehdi");

        Compte[] ctab1 = { c2, c3 };
        Compte[] ctab2 = { c4, c5 };
        Compte[] ctab3 = { c6 };
        Compte[] ctab4 = { c7 };

        c1.beneficiaires = ctab1;
        c2.beneficiaires = ctab2;
        c3.beneficiaires = ctab3;
        c5.beneficiaires = ctab4;

        // .....c1.....
        // ...../\.....
        // ...c2..c3...
        // .../\.......
        // .c4..c5.....
        // ..\.........
        // ...c6.......
        // ....\.......
        // .....c7.....

        afficheChaineBeneficiaires(c1);
        System.out.println(sommeChaineBeneficiaires(c1));
    }
}
