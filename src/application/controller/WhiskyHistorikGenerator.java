package application.controller;

import application.model.*;

import java.util.HashSet;
import java.util.Set;

public class WhiskyHistorikGenerator {

    private final Set<VæskePåFad> væskerPåFad = new HashSet<>();
    private final Set<Destillat> destillater = new HashSet<>();
    private final Set<Fad> fade = new HashSet<>();
    private final Set<Mark> marker = new HashSet<>();
    private final Set<Korn> korn = new HashSet<>();
    private final Set<RygeMatriale> rygeMatrialer = new HashSet<>();

    public String genererWhiskyHistorik(FærdigProdukt færdigProdukt) {
        initalize(færdigProdukt);
        StringBuilder historik = new StringBuilder();
        historik.append(oprindelse()).append("\n\n");

        if (!rygeMatrialer.isEmpty())
            historik.append(røgetMed()).append("\n\n");

        // TODO: 19/05/2024 Har væsken været omhældt? Kan først laves efter UC4:

        return historik.toString();
    }

    private String røgetMed() {
        return "Røget med " + formatSentence(rygeMatrialer.toString());
    }

    private void initalize(FærdigProdukt færdigProdukt) {
        for (Aftapning aftapning : færdigProdukt.getAftapninger()) {
            væskerPåFad.add(aftapning.getVæskePåFad());
        }

        for (VæskePåFad væskePåFad : væskerPåFad) {
            destillater.addAll(væskePåFad.getDestillatBlandning());
            fade.add(væskePåFad.getFad());
        }

        for (Destillat destillat : destillater) {
            Maltbatch maltbatch = destillat.getMaltbatch();
            marker.add(maltbatch.getMark());
            korn.add(maltbatch.getKorn());

//            RygeMatriale rygeMatriale = destillat.getRygemateriale();
//            if (rygeMatriale != null)
//                rygeMatrialer.add(rygeMatriale);
        }
    }

    private String oprindelse() {
        StringBuilder kornBuilder = new StringBuilder();
        StringBuilder markBuilder = new StringBuilder();

        korn.forEach(korn -> kornBuilder.append(korn.type()));
        marker.forEach(mark -> markBuilder.append(mark.lokation()).append(" "));

        String markstr = "mark";
        String[] markerArray = markBuilder.toString().split(" ");

        if (markerArray.length >= 2) {
            markstr = "marker";
        }

        return kornBuilder.toString() + " sået og høstet på Lars' " + markstr + " " + formatSentence(markBuilder.toString());
    }

    private String formatSentence(String sentence) {
        sentence = sentence.trim();
        String[] words = sentence.split(" ");

        if (words.length < 2) {
            return sentence;
        }

        StringBuilder formattedSentence = new StringBuilder();
        for (int i = 0; i < words.length - 1; i++) {
            formattedSentence.append(words[i]);

            if (i < words.length - 2) {
                formattedSentence.append(", ");
            }
        }

        formattedSentence.append(" og ").append(words[words.length - 1]);
        return formattedSentence.toString();
    }


}


//Sået og høstet på Lars' marker Kvolbæk og Stadsgaard
//
//Tørverøget med tørv fra vores venner i Moselauget i Moseby
//
//Modnet i 3 år på omhyggeligt valgte ex-bourbonfade
//
//Tappet ved 55,5% ABV
//
//
//Der er altid fuld sporbarhed fra den enkelte aftapning til den enkelte mark.
//        TØRV 2.1 er tørverøget Single Malt & Single Farm Whisky modnet på ex-bourbon fade.
//
//
//        70 cl. Single Malt Whisky
//55,5% ABV
//3 år modnet på ex-bourbonfade
//391 flasker fra dette batch 2.1
