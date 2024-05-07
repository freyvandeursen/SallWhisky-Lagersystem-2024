package application.model;

public class Maltbatch {
    String kornsort;
    String mark;
    int batchNummer;

    public Maltbatch(String kornsort, String mark, int batchNummer) {
        this.kornsort = kornsort;
        this.mark = mark;
        this.batchNummer = batchNummer;
    }

    public String getKornsort() {
        return kornsort;
    }

    public void setKornsort(String kornsort) {
        this.kornsort = kornsort;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public int getBatchNummer() {
        return batchNummer;
    }

    public void setBatchNummer(int batchNummer) {
        this.batchNummer = batchNummer;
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
