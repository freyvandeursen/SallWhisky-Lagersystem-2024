package application.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Medarbejder {
    private String navn;
    private UUID id;
    private final List<Destillat> destillater = new ArrayList<>();
    private final List<Påfyldning> påfyldninger = new ArrayList<>();

    @Override
    public String toString() {
        return navn;
    }

    public Medarbejder(String navn) {
        this.navn = navn;
        this.id = UUID.randomUUID();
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

    public String getNavn() {
        return navn;
    }

    public List<Destillat> getDestillater() {
        return destillater;
    }

    public List<Påfyldning> getPåfyldninger() {
        return påfyldninger;
    }

    public UUID getId() {
        return id;
    }
}
