package application.controller;
import application.model.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WhiskyHistorikGenerator {
    private final Set<VæskePåFad> væskerPåFad = new HashSet<>();
    private final Set<Destillat> destillater = new HashSet<>();
    private final Set<Fad> fade = new HashSet<>();
    private final Set<Mark> marker = new HashSet<>();
    private final Set<Korn> korn = new HashSet<>();
    private final Set<RygeMatriale> rygeMatrialer = new HashSet<>();
    private final Set<Medarbejder> medarbejdere = new HashSet<>();
    private FærdigProdukt færdigProdukt;

    public WhiskyHistorikGenerator(FærdigProdukt færdigProdukt) {
        this.færdigProdukt = færdigProdukt;
        initalize(færdigProdukt);
    }

    public String genererWhiskyHistorik() {
        StringBuilder historik = new StringBuilder();
        historik.append(oprindelse()).append("\n\n");

        if (!rygeMatrialer.isEmpty())
            historik.append(røgetMed()).append("\n\n");

        historik.append(destillatør()).append("\n\n");

        historik.append(sammensætning()).append("\n\n");

        // TODO: 19/05/2024 Har væsken været omhældt? Kan først laves efter UC4:
        // TODO: 20/05/2024 Fade information mangler generalt

//        Fade: 2 x ex-Pedro Ximénez sherry hogsheads

        historik.append("Modnet " + færdigProdukt.alder() + " år på ");
        historik.append(fade.toString()).append("\n\n");

        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        historik.append("Tappet ved " + decimalFormat.format(færdigProdukt.abv() * 100) + "% ABV").append("\n\n");

        historik.append(fortyndet()).append("\n\n");

        String peated = peated();
        String serie = færdigProdukt.getSerie();

        historik.append("Der er altid fuld sporbarhed fra den enkelte aftapning til den enkelte mark.").append("\n\n");
        historik.append("Navn: " + færdigProdukt.getNavn()).append(", Serie: " + (serie == null ? "Ingen, " : serie + ", ")).append(peated).append(", Single Malt ").append((færdigProdukt.getVandMængde() == 0) ? " CASK STRENGTH " : "").append("& økologisk Single Farm Whisky").append("\n\n");

        historik.append("70 cl. Single Malt Whisky ").append("\n");
        historik.append(færdigProdukt.fyldteFlasker() + " flasker fra dette batch " + ((serie == null) ? "" : serie)).append("\n\n");

        historik.append("Det her særlige produkt er noget som vi virkelig brænder for, og har udviklet med kærlighed til en god Whisky." + "\n\n" + "Vi her hos Sall whiskydestilleri håber du kommer til at nyde den gode whisky." + "\n" + "God fornøjelse!");
        return historik.toString();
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

            RygeMatriale rygeMatriale = destillat.getRygemateriale();
            if (rygeMatriale != null)
                rygeMatrialer.add(rygeMatriale);

            medarbejdere.add(destillat.getMedarbejder());
        }
    }

    private String oprindelse() {
        StringBuilder kornBuilder = new StringBuilder();
        StringBuilder markBuilder = new StringBuilder();

        korn.forEach(korn -> kornBuilder.append(korn.type()));
        marker.forEach(mark -> markBuilder.append(mark.lokation()).append(" "));

        String markLabel = marker.size() > 1 ? "marker" : "mark";

        return formatSentence(kornBuilder.toString()) + " sået og høstet på Lars' " + markLabel + " " + formatSentence(markBuilder.toString());
    }

    private String røgetMed() {
        StringBuilder typer = new StringBuilder();
        StringBuilder oprindelser = new StringBuilder();
        for (RygeMatriale rygeMatriale : rygeMatrialer) {
            typer.append(rygeMatriale.type()).append(" ");
            oprindelser.append(rygeMatriale.oprindelse()).append(" ");
        }
        return "Røget med " + formatSentence(typer.toString()) + " fra vores venner i " + formatSentence(oprindelser.toString());
    }

    private String peated() {
        return rygeMatrialer.size() < 1 ? "Non-peat" : "Peated";
    }

    private String destillatør() {
        StringBuilder medarbejderBuilder = new StringBuilder();
        medarbejdere.forEach(medarbejder -> medarbejderBuilder.append(medarbejder.getNavn()).append(" "));
        return "Dobbelt destilleret af vores dygtige " + ((medarbejdere.size() >= 2) ? "medarbejdere " : "medarbejder ") + formatSentence(medarbejderBuilder.toString());
    }

    private String sammensætning() {
        StringBuilder destilatBuilder = new StringBuilder();
        destillater.forEach(destillat -> destilatBuilder.append(destillat.getNewMake()).append(" "));
        return "Whiskyen er sammensat af " + ((destillater.size() > 1) ? "destillaterne " : "destillatet ") + formatSentence(destilatBuilder.toString());
    }

    private String fortyndet() {
        double vandMængde = færdigProdukt.getVandMængde();
        if (vandMængde > 0) {
            return "Whiskyen er blevet fortyndet med " + vandMængde + " liter vand.\n\n" +
                    "Vandet kommer som sædvaneligt fra en kilde lige ved siden af destilleriet";
        }
        return "Whiskyen er ikke fortyndet med vand og har derfor mærket Cask Strenght.";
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
