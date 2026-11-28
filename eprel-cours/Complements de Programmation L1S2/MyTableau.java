public class MyTableau {
    int[] tableau;
    int longueur;

    public MyTableau() {
        this.tableau = new int[3];
        this.longueur = 0;
    }

    public String toString() {
        String s = "[";
        for (int i = 0; i < this.longueur - 1; i++) {
            s = s + this.tableau[i] + ",";
        }
        s = s + this.tableau[this.longueur - 1] + "]";
        return s;
    }

    public void add(int val) {
        if (this.longueur >= this.tableau.length) {
            int[] newTableau = new int[this.tableau.length * 2];
            for (int i = 0; i < this.tableau.length; i++) {
                newTableau[i] = this.tableau[i];
            }
            this.tableau = newTableau;
        }
        this.tableau[this.longueur] = val;
        this.longueur++;
    }

    public void delete(int pos) {
        for (int i = pos + 1; i < this.tableau.length; i++) {
            this.tableau[i - 1] = this.tableau[i];
        }
        this.longueur--;
    }

    public int get(int pos) {
        return this.tableau[pos];
    }

    public boolean estTrie() {
        for (int i = 0; i < this.longueur - 1; i++) {
            if (this.tableau[i] > this.tableau[i + 1]) {
                return false;
            }
        }
        return true;
    }

}
