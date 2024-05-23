package application.model;

public class Maltbatch {
    private Korn korn;
    private Mark mark;
    private int batchNummer;
    private static int batchNummerCounter = 0;

    public Maltbatch(Korn korn, Mark mark) {
        this.korn = korn;
        this.mark = mark;
        this.batchNummer = ++batchNummerCounter;
    }

    public Korn getKorn() {
        return korn;
    }

    public Mark getMark() {
        return mark;
    }

    public int getBatchNummer() {
        return batchNummer;
    }

    @Override
    public String toString() {
        return "Batchnr: " + batchNummer + " maltet " + korn + " fra " + mark;
    }

}
