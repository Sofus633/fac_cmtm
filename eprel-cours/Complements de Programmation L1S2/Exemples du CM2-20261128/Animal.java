public class Animal {
    String nom;
    int age;

    // méthode statique
    public static void ditBonjour() {
        System.out.println("Bonjour");
    }

    // Un constructeur c'est comme une méthode d'isntance mais :
    // - il s'apelle comme la classe
    // - pas de type de retour
    // - il a (très souvent) des arguments
    // - on peut avoir différents constructeurs avec différents nombres d'arguments
    // (surcharge de méthode)

    // voici des constructeurs avec différents arguments
    public Animal() {
        this.nom = "John Doe";
        this.age = 1;
    }

    public Animal(int age) {
        this.nom = "John Doe";
        this.age = age;
    }

    public Animal(String nom) {
        this.nom = nom;
        this.age = 1;
    }

    public Animal(int age, String nom) {
        this.nom = nom;
        this.age = age;
    }

    public Animal(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    // méthodes d'instance
    // sans this
    public int vieillit() {
        age++;
        return age;
    }

    public void afficheNom() {
        System.out.println(nom);
    }

    // avec this
    public String changeNom(String nom) {
        this.nom = nom;
        return nom;
    }

    // Pour afficher une classe de façon jolie, on peut définir une méthode qui
    // s'appelle toString()
    // - elle ne prend pas d'argument
    // - elle retourne une String
    // - elle est publique (important)
    // - quand on println un objet, c'est cette String est affichée

    // méthode toString pour println l'objet
    public String toString() {
        String s = "Je suis " + this.nom + " et j'ai " + this.age + ((this.age > 1) ? " ans" : " an");
        return s;
    }

}
