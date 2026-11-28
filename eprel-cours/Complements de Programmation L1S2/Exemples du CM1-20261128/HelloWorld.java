
/* 
=================================================================================
INTRODUCTION
=================================================================================

Robusta : Langage simplifié

Il ne supporte pas : 
- plusieurs fichiers 
- utilisation de librairies
- fonctionnalités supplémentaires

Robusta est basé sur Java

_________________________________________________________________________________
Robusta:

toto.jvs -------- compilation ---------> toto.jar
texte              xxx.java            java archive
                                            |
                                            ------> execution par une machine virtuelle


_________________________________________________________________________________
Java: 

toto.java ---------- compilation ---------> toto.class 
texte                                      java byte code
                                                |
                                                ------> execution par une machine virtuelle


_________________________________________________________________________________
C: 

toto.c ---------- compilation ---------> a.out 
texte                                    fichier executable
                                                |
                                                ------> execution par l'OS                                                

_________________________________________________________________________________
Python: 

toto.py 
texte                                   
  |
  --------> execution par un interpréteur 


=================================================================================

Un fichier ".jar" :
- java archive 
- ensemble de fichiers .class
- basé sur .zip
- les fichiers peuvent être extraits
- un .jar peut êtr erendu directement executable

=================================================================================

Terminologie : 

-Fonction : 
    - ensemble d'instructions
    - retourne une valeur
-Procédure :
    - ensemble d'instructions
    - retourne rien (void)-Procédure :
-Méthode :    
    - fonction/procédure qui est liée à une classe
    - jargon lié à la programmation orientée objet 

en Java : tout appartient à une classe => on n'utilise que des méthodes

=================================================================================
Conventions de nommage : 

Classes : upper camel case 
    class Raster
    class ImageSprite

Méthodes : lower camel case 
    void run()
    int sommeInt(int a, int b)

Variables : lower camel case
    int maVariable;


=================================================================================
Mon premier fichier java commence ci-dessous 
*/

public class HelloWorld {

    // tout appartient à une classe
    // mot clé public --> vous le verrez l'année prochaine, pour l'instant on le met
    // (plus ou moins) partout

    public static int sommeTableau(int[] tab) {

        // mot clé static -> on l'explique plus en détails la semaine prochaine
        // on peut utiliser cette méthode dans d'autres fichiers avec le nom de la
        // classe

        int res = 0;

        for (int i = 0; i < tab.length; i++) {
            res = res + tab[i];
        }
        return res;
    }

    public static void swap(int[] tab, int i, int j) {
        int temp = tab[j];
        tab[j] = tab[i];
        tab[i] = temp;
    }

    public static void main(String[] args) {
        // String[] args : facultatif (on peut appeler main sans argument), c'est un
        // tableau d'arguments passé à la méthode main quand on exécute
        // le programme (dans un terminal)
        //
        //
        // plus précisément: si j'exécute dans un terminal avec "java HelloWorld toto
        // toto2"
        // le tableau args prend la valeur
        // args[0] -> "toto"
        // args[1] -> "toto2"

        IO.println("Bonjour");
        // println s'utilise avec IO. devant

        int[] myTab = { 12, 32, 12 };
        IO.println(sommeTableau(myTab));

        for (int i = 0; i < args.length; i++) {
            IO.println(args[i]);
        }

        String s = IO.readln("Donne moi un nom");
        // pour entrer une chaine de caractère (une ligne), le message passé en
        // argument est affiché, la chaine tapée est retournée
        IO.println(s);
        IO.println("Ton nom est " + s);

        String s2 = IO.readln("Donne moi ton age");
        // Conversion string to int
        int age = Integer.valueOf(s2);
        // ou
        age = Integer.parseInt(s2);

        age = age + 1;
        IO.println("Tu as vieiili, tu as maintenant " + age + "ans");

        int myInt = 142;
        // Conversion int to string
        String s3 = String.valueOf(myInt);
        // ou
        s3 = Integer.toString(myInt);
        // ou
        s3 = "une string " + myInt;
        IO.println(s3);

        // ce qui ne change pas par rapport à Robusta :
        // - les tableaux
        // - les boucles
        // - les calculs

        // ce qui ne change presque pas
        // - fonctions/méthodes (on ajoute public et des fois static)

        // ce qui change
        // - quand on utilise plusieurs fichiers, il faut tout mettre dans des classes

        Animal a = new Animal();
        a.age = 1;
        a.espece = "chien";
        a.nom = "rantanplan";

        a.age = a.age + 1;

        IO.println(a.nom + " a " + a.age + " ans");

        // utilisation des méthodes d'autres classes / fichiers
        int[] myTab2 = { 3, 4, 5 };
        Tableaux.swap(myTab2, 0, 1);
        // on appelle une méthode statique d'une autre classe/fichier avec
        // NomClasse.nomMéthode()
        Tableaux.afficheTableau(myTab);

        String message = "stop";
        Voiture.afficheMessage(message);

        // mais donc... IO et String et Integer sont aussi des classes avec des méthodes
        // leur documentation est donnée sur:
        // https://docs.oracle.com/en/java/javase/24/docs/api/index.html

        // String n'est pas un type, c'est une classe !
        // les string sont donc des objets
        // ils ont des méthodes utilisables sur eux

        String s4 = "Blabla toto";
        IO.println(s4.length());

        String t = s4.substring(3, 8);
        IO.println(t);

        for (int i = 0; i < t.length(); i++) {
            IO.println(t.charAt(i));
        }

        int[] myTab3 = { 12, 34, 56, 78 };
        Tableaux.afficheDebut(myTab3);
        Tableaux.afficheDebut(myTab3, 3);
        // surcharge de méthode (même nom mais nombre de paramètres différents)

        // String est une classe
        // mais char est un type
        // attention : guillemets simple ' ' pour char, double " " pour String

        char myChar = 'a';

    }
}