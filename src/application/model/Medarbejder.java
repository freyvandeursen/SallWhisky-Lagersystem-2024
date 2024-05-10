package application.model;

import java.util.ArrayList;
import java.util.List;

public class Medarbejder {
    private String navn;
    private static int id = 0;
    private final List<Destillat> destillater = new ArrayList<>();
    private final List<Påfyldning> påfyldninger = new ArrayList<>();

    @Override
    public String toString() {
        return navn;
    }

    public Medarbejder(String navn) {
        this.navn = navn;
        this.id = ++id;
    }

    public void addPåfyldning(Påfyldning påfyldning) {
        if (!påfyldninger.contains(påfyldning)) {
            påfyldninger.add(påfyldning);
        }
    }

    public void addDestillat(Destillat destillat) {
        if (!destillater.contains(destillat)) {
            destillater.add(destillat);
        }
    }
}
