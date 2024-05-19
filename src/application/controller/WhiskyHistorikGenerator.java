package application.controller;

import application.model.*;

import java.util.ArrayList;
import java.util.List;

public class WhiskyHistorikGenerator {

    private final List<VæskePåFad> væskerPåFad = new ArrayList<>();
    private final List<Destillat> destillater = new ArrayList<>();

    public String genererWhiskyHistorik(FærdigProdukt færdigProdukt) {
        StringBuilder historik = new StringBuilder();

        for (Aftapning aftapning : færdigProdukt.getAftapninger()) {
            addVæskePåFad(aftapning.getVæskePåFad());
        }

        historik.append("Whiskyen består af " + væskerPåFad);

        for (VæskePåFad væskePåFad : væskerPåFad) {
            for (Påfyldning påfyldning : væskePåFad.getPåfyldninger()) {
                System.out.println("Destillat blandning fra påfyldning " + påfyldning.getDestillatBlandning());
            }
            System.out.println(væskePåFad.getDestillatBlandning());
            destillater.addAll(væskePåFad.getDestillatBlandning());
        }

        historik.append("\n" + "whikyen består af destillaterne " + destillater);


        for (Destillat destillat : destillater) {
            destillat.getMaltbatch();
        }

        return historik.toString();
    }

    private void addVæskePåFad(VæskePåFad væskePåFad) {
        if (!væskerPåFad.contains(væskePåFad)) {
            væskerPåFad.add(væskePåFad);
        }
    }

    private void addDestillat(Destillat destillat) {
        if (!destillater.contains(destillat)) {
            destillater.add(destillat);
        }
    }
}
