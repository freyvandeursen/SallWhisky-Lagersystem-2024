package application.model;

public class Plads {
    int pladsNr;
    int række;
    Reol reol;
    Fad fad;

    public Plads(int række, int hyldeNr) {
        this.pladsNr = hyldeNr;
        this.række = række;
    }
}
