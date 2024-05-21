package application.model;

import java.util.ArrayList;
import java.util.List;

public class Lager {
    String lokation;
    List<Reol> reoler = new ArrayList<>();
    int reolId = 0;

    public Lager(String lokation) {
        this.lokation = lokation;
    }

    public Reol addReol(int højde, int længde) {
        Reol reol = new Reol(reolId, højde, længde, this);
        reolId++;
        return reol;
    }

    public String getLokation() {
        return lokation;
    }
}
