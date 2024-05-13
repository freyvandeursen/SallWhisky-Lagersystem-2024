package application.model;

public class Maltbatch {
    private String kornsort;
    private String mark;
    private int batchNummer;
    private static int batchNummerCounter = 0;

    public Maltbatch(String kornsort, String mark) {
        this.kornsort = kornsort;
        this.mark = mark;
        this.batchNummer = ++batchNummerCounter;
    }

    public String getKornsort() {
        return kornsort;
    }

    public String getMark() {
        return mark;
    }

    public int getBatchNummer() {
        return batchNummer;
    }

    @Override
    public String toString() {
        return "Maltbatch{" +
                "kornsort='" + kornsort + '\'' +
                ", mark='" + mark + '\'' +
                ", batchNummer=" + batchNummer +
                '}';
    }

}
