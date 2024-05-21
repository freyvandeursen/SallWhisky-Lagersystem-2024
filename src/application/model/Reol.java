package application.model;

public class Reol {
    int reolID;
    int højde;
    int længde;
    Lager lager;
    Plads[][] pladser = new Plads[0][0];

    public Reol(int reolID, int højde, int længde, Lager lager) {
        this.reolID = reolID;
        this.højde = højde;
        this.længde = længde;
        this.lager = lager;
        this.pladser = new Plads[længde][højde];
        for (int i = 0; i < længde; i++) {
            for (int j = 0; j < højde; j++) {
                pladser[i][j] = new Plads(i, j);
            }
        }
    }
}
