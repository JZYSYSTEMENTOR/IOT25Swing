package Mattias;

public class Hund {
    String namn;
    String ras;
    int alder;
    private double vikt;

    // kan egentligen vara bra att göra getter och setter för alla ovanstående
    // attribut.

    public double getVikt() {
        return vikt;
    }

    public void setVikt(double vikt) {
        this.vikt = vikt;
    }

}
