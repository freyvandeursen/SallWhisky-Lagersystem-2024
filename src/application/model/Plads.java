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

    public Reol getReol() {
        return reol;
    }

    public void setReol(Reol reol) {
        this.reol = reol;
    }

    public Fad addFadTilPlads(Fad fad) {
        if (this.getFad() != null) {
            this.getFad().setPlads(null);
            this.setFad(null);
        }
        if (fad.getPlads() != null) {
            fad.getPlads().setFad(null);
        }
       this.fad = fad;
       fad.setPlads(this);
       return fad;
    }

    public int getPladsNr() {
        return pladsNr;
    }

    public int getRække() {
        return række;
    }

    public Fad getFad() {
        return fad;
    }

    public void setFad(Fad fad) {
        this.fad = fad;
    }

    @Override
    public String toString() {
        String info = "Ledig";
        if (fad != null)
        info = "Fad: " + fad.getFadnr();

        return "Række: " + række + " Plads: " + pladsNr + " " + info;
    }
}
