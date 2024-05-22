package application.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VæskePåFadTest {

    private DestillatAndel destillatAndel;
    private Påfyldning påfyldning;
    private Destillat destillat;
    private Medarbejder medarbejder;
    private Maltbatch maltbatch;
    private Korn korn;
    private Mark mark;
    private Fad fad;
    private VæskePåFad væskePåFad;
    private FærdigProdukt færdigProdukt;
    private Aftapning aftapning;

    @BeforeEach
    void setup() {
        medarbejder = new Medarbejder("Dennis");
        korn = new Korn("Byg");
        mark = new Mark("Bøhlandet", "Lars tyndskid");
        fad = new Fad("Fadpusheren fra Italien", "Italien", "Exsherry", 250);
        maltbatch = new Maltbatch(korn, mark);
        væskePåFad = new VæskePåFad(fad);
        påfyldning = new Påfyldning(fad, medarbejder, væskePåFad);
        destillat = new Destillat(LocalDate.of(2021, 05, 21), LocalDate.of(2024, 05, 21), 30, 60, medarbejder, maltbatch);
        destillatAndel = new DestillatAndel(20, påfyldning, destillat);
        færdigProdukt = new FærdigProdukt();

    }

    @Test
    void sidstePåfyldningsDato() {
        påfyldning.setDato(LocalDate.of(2021, 05, 21));
        væskePåFad.addPåfyldning(påfyldning);
        LocalDate actual = væskePåFad.sidstePåfyldningsDato();
        LocalDate expected = LocalDate.of(2021, 05, 21);
        assertEquals(expected, actual);

    }

    @Test
    void alder() {
        påfyldning.setDato(LocalDate.of(2021, 05, 22));
        væskePåFad.addPåfyldning(påfyldning);
        double actual = væskePåFad.alder();
        double expected = 3;
        assertEquals(expected,actual);
    }

    @Test
    void abv() {
        væskePåFad.addPåfyldning(påfyldning);
        double actual = væskePåFad.abv();
        double expected = 0.6;
        assertEquals(expected,actual);
    }

    @Test
    void addPåfyldning(){
        væskePåFad.addPåfyldning(påfyldning);
        double actual = væskePåFad.getMængde();
        double expected = 20;
        assertEquals(expected,actual);
    }


    @Test
    void addAftapning(){
        væskePåFad.addPåfyldning(påfyldning);
        //Metoden på addAftapning kaldes i constructoren
        aftapning = new Aftapning(væskePåFad, 5,færdigProdukt);
        double actual = væskePåFad.getMængde();
        double expected = 15;
        assertEquals(expected,actual);
    }

    @Test
    void addAftapningTilTom(){
        væskePåFad.addPåfyldning(påfyldning);
        //Metoden på addAftapning kaldes i constructoren
        aftapning = new Aftapning(væskePåFad, 20,færdigProdukt);
        double actual = væskePåFad.getMængde();
        double expected = 0;
        assertEquals(expected,actual);
        assertTrue(væskePåFad.isTom());
    }

    @Test
    void removeAftapning(){
        væskePåFad.addPåfyldning(påfyldning);
        aftapning = new Aftapning(væskePåFad, 5, færdigProdukt);
        væskePåFad.removeAftapning(aftapning);
        double actual = væskePåFad.getMængde();
        double expected = 20;
        assertEquals(expected,actual);
    }

    @Test
    void removeAftapningFraTom(){
        væskePåFad.addPåfyldning(påfyldning);
        aftapning = new Aftapning(væskePåFad, 20, færdigProdukt);
        væskePåFad.removeAftapning(aftapning);
        double actual = væskePåFad.getMængde();
        double expected = 20;
        assertEquals(expected,actual);
        assertFalse(væskePåFad.isTom());
    }
}