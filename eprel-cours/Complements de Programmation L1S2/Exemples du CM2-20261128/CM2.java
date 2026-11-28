/*
Classes : 

--------------------------------------------------
Classe      |   Attributs/champs (données)
--------------------------------------------------
Personne    |   Nom
            |   Age              
            |   Genre
            |   Métier
            --------------------------------------
            |   Fonctionnalités (méthodes)
            --------------------------------------
            |   Marcher()
            |   Manger()
            |   Dormir()
            |   Travailler()
--------------------------------------------------


Exemples de classes et instances de classes:

--------------------------------
Classe      |   Objet 
--------------------------------
Animal      |   Chien
            |   Chat
            |   Mouton          
--------------------------------
Voiture     |   Volvo
            |   Audi
            |   Toyota

Une classe: c'est un template / patron / modèle
Un objet : c'est une INSTANCE d'une classe

Aujourd'hui : 
- classe publique
- une classe par fichier 
- même nom de classe et fichier


Rappel: méthode = fonction dans une classe 

***** En java : deux types de méthodes 
- STATIQUE:
    - elle est associée à la classe 
    - on l'appelle (éxecute) avec le nom de la classe
- D'INSTANCE :
    - elle est associée à un objet 
    - on l'appelle avec le nom de l'objet 
*****

Syntaxe : 
- méthode statique : mot clé "static"
- méthode d'instance : pas de mot clé 

Voir fichier Toto.java pour un premier exemple avec une méthode statique et une méthode d'instance 



*/

import java.util.Random;

public class CM2 {

    public void main() {

        // la méthode main est le point de départ d’un programme. C’est la première
        // méthode qui s’exécute quand on lance un programme Java.

        // - Elle démarre le programme
        // - Sans elle, Java ne sait pas quoi exécuter
        // - Elle contient les instructions principales du programme

        // Appel d'une méthode statique de Toto.java :
        int a = Toto.f(3);
        IO.println(a);

        Toto t = new Toto();
        // t est un objet, une instance de la classe Toto
        // Appel d'une méthode d'instance:
        int b = t.g(3);
        IO.println(b);

        // Exemples d'appel de méthodes statiques de la classe Math (classe de l'API)
        double e = Math.exp(0.4);
        double f = Math.asin(2.1);

        // Exemples d'appel de méthodes d'instances de la classe String
        String s = "blabla";
        IO.println(s.length());
        IO.println(s.substring(2, 4));
        IO.println(s.equals("blabla"));

        // ***** Une autre notion très importante : le mot clé "this": voir fichier
        // Toto.java
        // *****
        Toto t2 = new Toto();
        t2.x = 1;
        IO.println(t2.test(2));

        // ***** Une autre notion très importante : les constructeurs : voir fichier
        // Animal.java
        //
        // public class Animal{
        // ㅤint age;
        // ㅤString nom;
        // ㅤ// voici un constructeur:
        // ㅤpublic Animal(int age, String nom){
        // ㅤㅤthis.age = age;
        // ㅤㅤthis.nom = nom;
        // ㅤ}
        // }
        //
        // Un constructeur c'est comme une méthode d'instance mais :
        // - il s'appelle comme la classe
        // - pas de type de retour
        // - il a (très souvent) des arguments
        // - on peut avoir différents constructeurs avec différents nombres d'arguments
        // (surcharge de méthode)
        // *****

        // exemple d'appels de constructeurs :
        Animal p = new Animal("Chaminou", 2);
        Animal q = new Animal("Milou");

        // ***** Une dernière notion très importante : la méthode d'affichage de la
        // classe : voir fichier Animal.java
        //
        // Pour afficher une classe de façon jolie, on peut définir une méthode qui
        // s'appelle toString()
        // - elle ne prend pas d'argument
        // - elle retourne une String
        // - elle est publique (important)
        // - quand on println un objet, c'est cette String est affichée
        // *****

        Animal c = new Animal("Rantanplan", 3);
        // on a écrit une méthode toString donc on peut maintenant println un objet de
        // la classe Animal
        IO.println(c);

        // exemple d'utilisation de la classe Random :
        Random r = new Random();
        IO.println(r.nextInt()); // appel d'une méthode d'instance

        // afficher un nombre aleatoire entre 0 et 8 :
        IO.println(r.nextInt(9));
        // moyenne d'un certain nombre de tirages aléatoires
        IO.println(CM2.mean(r, 9)); // appel d'une méthode statique (de la classe actuelle, mettre le nom de la
                                    // classe est facultatif)
        IO.println(mean(r, 9)); // appel d'une méthode statique (de la classe actuelle)
    }

    public static double mean(Random r, int b) {
        double s = 0;
        for (int i = 0; i < 100; i++) {
            s = s + r.nextInt(b);
        }
        return s / 100;
    }

}

/*
 * À retenir absolument :
 * - méthode statique / d'instance
 * - mot clé this
 * - constructeurs
 * - toString
 */