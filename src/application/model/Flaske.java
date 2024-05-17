package application.model;

public class Flaske {
    private double størrelse;
    private int flaskenr;
    private FærdigProdukt færdigProdukt;

    public Flaske(double størrelse, int flaskenr, FærdigProdukt færdigProdukt) {
        this.størrelse = størrelse;
        this.flaskenr = flaskenr;
        this.færdigProdukt = færdigProdukt;
    }

    public double getStørrelse() {
        return størrelse;
    }

}
