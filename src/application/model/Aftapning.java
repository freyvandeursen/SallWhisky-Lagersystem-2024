package application.model;

public class Aftapning {

    private VæskePåFad væskePåFad;
    private FærdigProdukt færdigProdukt;
    private double mængde;

    public Aftapning(VæskePåFad væskePåFad, double mængde, FærdigProdukt færdigProdukt) {
        this.væskePåFad = væskePåFad;
        væskePåFad.addAftapning(this);
        this.færdigProdukt = færdigProdukt;
        this.mængde = mængde;
    }

    public double getMængde() {
        return mængde;
    }

    public VæskePåFad getVæskePåFad() {
        return væskePåFad;
    }

    public FærdigProdukt getFærdigProdukt() {
        return færdigProdukt;
    }

    @Override
    public String toString() {
        return "Aftapning{" +
                "væskePåFad=" + væskePåFad +
                ", færdigProdukt=" + færdigProdukt +
                ", mængde=" + mængde +
                '}';
    }
}
