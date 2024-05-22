package application.controller;

import application.model.Aftapning;
import application.model.FærdigProdukt;
import application.model.VæskePåFad;
import storage.Storage;

import java.util.List;

public class FærdigProduktController {
    public FærdigProdukt opretFærdigProdukt() {
        FærdigProdukt færdigProdukt = new FærdigProdukt();
        return færdigProdukt;
    }

    public Aftapning opretAftapning(VæskePåFad væskePåFad, double mængde, FærdigProdukt færdigProdukt) {
        if (mængde > væskePåFad.getMængde()) {
            throw new IllegalArgumentException("Angivet mængde overskrider fadmængden");
        } else {
            Aftapning aftapning = færdigProdukt.opretAftapning(væskePåFad, mængde);
            return aftapning;
        }
    }

    public void fortrydAftapning(FærdigProdukt færdigProdukt, Aftapning aftapning) {
        færdigProdukt.removeAftapning(aftapning);
        VæskePåFad væskePåFad = aftapning.getVæskePåFad();
        væskePåFad.removeAftapning(aftapning);
    }

    public FærdigProdukt færdiggørFærdigProdukt(FærdigProdukt færdigProdukt, String navn, String serie) {
        færdigProdukt.setNavn(navn);
        if (!serie.isEmpty())
            færdigProdukt.setSerie(serie);

        Storage.addFærdigProdukt(færdigProdukt);
        return færdigProdukt;
    }

    public void setVandMængde(FærdigProdukt færdigProdukt, double vandmængde) {
        færdigProdukt.setVandMængde(vandmængde);
    }

    public double abv(FærdigProdukt færdigProdukt) {
        return færdigProdukt.abv();
    }

    public void anullerOpretelse(List<Aftapning> aftapninger) {
        for (Aftapning aftapning : aftapninger) {
            VæskePåFad væskePåFad = aftapning.getVæskePåFad();
            væskePåFad.removeAftapning(aftapning);
        }
    }
}
