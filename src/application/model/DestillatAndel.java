package application.model;

public class DestillatAndel {
    private double mængde;
    private Destillat destillat;
    private Påfyldning påfyldning;

    public DestillatAndel(double mængde, Påfyldning påfyldning, Destillat destillat) {
        this.mængde = mængde;
        this.destillat = destillat;
        this.påfyldning = påfyldning;
        påfyldning.addDestillatAndel(this);
    }

    public double getMængde() {
        return mængde;
    }

    public double abv() {
        return destillat.abv();
    }

    public Destillat getDestillat() {
        return destillat;
    }

    public Påfyldning getPåfyldning() {
        return påfyldning;
    }

    @Override
    public String toString() {
        return mængde + ", " + destillat;
    }

    public double getAlkoholMængde() {
        return destillat.abv() / 100 * mængde;
    }

    public void tilføjMængde(double mængde) {
        this.mængde += mængde;
    }
}
