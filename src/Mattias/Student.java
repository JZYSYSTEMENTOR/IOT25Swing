package Mattias;

public class Student {
    private String fornamn;
    private String efternamn;
    private int alder;
    private String skola;

    public Student(String namn, String efternamn, int alder, String skola) {
        fornamn = namn;
        this.efternamn = efternamn;
        this.alder = alder;
        this.skola = skola;
    }

    public String getNamn() {
        return fornamn + " " + efternamn;
    }

    public void setFornamn(String namn) {
        fornamn = namn;
    }

    public void setEfternamn(String efternamn) {
        this.efternamn = efternamn;
    }

    public int getAlder() {
        return alder;
    }

    public void setAlder(int alder) {
        this.alder = alder;
    }

    public String getSkola() {
        return skola;
    }

    public void setSkola(String skola) {
        this.skola = skola;
    }
}
