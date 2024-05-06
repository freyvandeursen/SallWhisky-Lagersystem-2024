package storage;

import application.model.Destillat;
import application.model.Fad;
import application.model.Maltbatch;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    private static List<Destillat> destillater;
    private static List<Fad> fade;
    private static List<Maltbatch> maltbatches;

    public Storage() {
        destillater = new ArrayList<Destillat>();
        fade = new ArrayList<Fad>();
        maltbatches = new ArrayList<>();
    }

    public static List<Destillat> getDestillater() {
        return new ArrayList<Destillat>(destillater);
    }

    public static List<Fad> getFade() {
        return new ArrayList<Fad>(fade);
    }
    public static List<Maltbatch> getMaltbatches() {
        return new ArrayList<Maltbatch>(maltbatches);
    }

    public static void addDestillat(Destillat destillat) {
        if (!destillater.contains(destillat)) {
            destillater.add(destillat);
        }
    }

    public static void addFad(Fad fad){
        if (!fade.contains(fad)) {
            fade.add(fad);
        }
    }
    public static void addMaltbatch(Maltbatch maltbatch){
        if (!maltbatches.contains(maltbatch)) {
            maltbatches.add(maltbatch);
        }
    }

}
