package application.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FærdigProduktTest {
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

    @BeforeEach
    public void setUp() {
        medarbejder = new Medarbejder("Dennis");
        korn = new Korn("Byg");
        mark = new Mark("Bøhlandet", "Lars tyndskid");
        fad = new Fad("Fadpusheren fra Italien", "Italien", "Exsherry", 250);
        maltbatch = new Maltbatch(korn,mark);
        væskePåFad = new VæskePåFad(fad);
        påfyldning = new Påfyldning(fad, medarbejder, væskePåFad);
        destillat = new Destillat(LocalDate.of(2021,05,21), LocalDate.of(2024,05,21), 30, 60, medarbejder, maltbatch);
        destillatAndel = new DestillatAndel(20,påfyldning, destillat);
        færdigProdukt = new FærdigProdukt();
    }

    @Test
    void opretAftapning() {
        Aftapning expected = færdigProdukt.opretAftapning(væskePåFad,5);
        Aftapning actual = færdigProdukt.getAftapninger().getFirst();
        assertEquals(expected, actual);
    }

    @Test
    void removeAftapning() {
        Aftapning toRemove = færdigProdukt.opretAftapning(væskePåFad,5);
        int expectedBeforeRemove = 1;
        int actualBeforeRemove = færdigProdukt.getAftapninger().size();
        assertEquals(expectedBeforeRemove, actualBeforeRemove);

        færdigProdukt.removeAftapning(toRemove);
        int expected = 0;
        int actual = færdigProdukt.getAftapninger().size();
        assertEquals(expected,actual);
    }

    @Test
    void opretFlaske() {
        //Flaske expected = færdigProdukt.opretFlaske(1.5);
        //Flaske actual = færdigProdukt.fyldteFlasker();
    }

    @Test
    void fyldteFlasker() {
        int expected = 1;
        færdigProdukt.opretFlaske(1.5);
        int actual = færdigProdukt.fyldteFlasker();
        assertEquals(expected, actual);
    }

    @Test
    void whiskyMængdeUVand() {
        færdigProdukt.opretAftapning(væskePåFad, 2);
        færdigProdukt.opretAftapning(væskePåFad,3);
        færdigProdukt.setVandMængde(2);
        double expected = 5;
        double actual = færdigProdukt.whiskyMængdeUdenVand();
        assertEquals(expected,actual);
    }

    @Test
    void totalMængde() {
        færdigProdukt.opretAftapning(væskePåFad, 2);
        færdigProdukt.opretAftapning(væskePåFad,3);
        færdigProdukt.setVandMængde(3);
        double expected = 8;
        double actual = færdigProdukt.totalMængde();
        assertEquals(expected,actual);
    }

    @Test
    void muligeFlaskeFyldningerLige() {
        færdigProdukt.opretAftapning(væskePåFad,5);
        færdigProdukt.opretAftapning(væskePåFad, 19);
        int expected = 16;
        int actual = færdigProdukt.muligeFlaskeFyldninger(1.5);
        assertEquals(expected,actual);
    }
    @Test
    void muligeFlaskeFyldningerSkæv() {
        færdigProdukt.opretAftapning(væskePåFad,5);
        færdigProdukt.opretAftapning(væskePåFad, 20);
        int expected = 16;
        int actual = færdigProdukt.muligeFlaskeFyldninger(1.5);
        assertEquals(expected,actual);
    }


    @Test
    void ABV() {
        væskePåFad.addPåfyldning(påfyldning);
        færdigProdukt.setVandMængde(2);
        færdigProdukt.opretAftapning(væskePåFad, 10);
        double actual = færdigProdukt.abv();
        double expected = 0.5;
        assertEquals(expected,actual);
    }

    @Test
    void setVandMængde() {
        færdigProdukt.opretAftapning(væskePåFad, 2);
        færdigProdukt.opretAftapning(væskePåFad,3);
        færdigProdukt.setVandMængde(3);
        færdigProdukt.setVandMængde(8);
        double expected = 8;
        double actual = færdigProdukt.getVandMængde();
        assertEquals(expected,actual);
    }
}