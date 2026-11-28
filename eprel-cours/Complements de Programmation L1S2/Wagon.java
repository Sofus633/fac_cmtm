public class Wagon {
    String type;
    int nombreDePlaces;
    Wagon prochain;
	
	public Wagon (String type, int nombreDePlaces) {
       this.nombreDePlaces = nombreDePlaces;
       this.type = type;
	}

    public static Wagon TrainCreation() {
    Wagon first = new Wagon("Loco",2);
    Wagon w = first;
    for (int i = 0; i < 10; i++) {
        w.prochain = new Wagon("Passagers", new java.util.Random().nextInt(125));
        w = w.prochain;
    }
    return first;
}


}



