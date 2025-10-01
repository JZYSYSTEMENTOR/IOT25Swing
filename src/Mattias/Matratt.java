package Mattias;
public class Matratt {
    String namn;
    String typ;
    double pris;
    int kalori;

    public Matratt(String namn, String typ, double pris, int kcal) {
        this.namn = namn;
        this.typ = typ;
        this.pris = pris;
        this.kalori = kcal;
    }

    public String toString() {
        return this.namn + "\n"
                + "pris:" + this.pris + "kr" + "\n"
                + "kalorier:" + this.kalori + "\n"
                + "typ:" + this.typ;
    }

}