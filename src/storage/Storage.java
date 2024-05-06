package storage;

import application.model.Destillat;
import application.model.Fad;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    private List<Destillat> destillater;
    private List<Fad> fade;

    public Storage() {
        destillater = new ArrayList<Destillat>();
        fade = new ArrayList<Fad>();
    }

    public List<Destillat> getDestillater() {
        return new ArrayList<Destillat>(destillater);
    }

    public List<Fad> getFade() {
        return new ArrayList<Fad>(fade);
    }

    public void addDestillat(Destillat destillat) {
        if (!destillater.contains(destillat)) {
            destillater.add(destillat);
        }
    }

    public void addFad(Fad fad){
        if (!fade.contains(fad)) {
            fade.add(fad);
        }
    }

}
