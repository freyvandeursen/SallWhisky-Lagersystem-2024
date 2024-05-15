package application.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DestillatTest {
    private Destillat destillat;
    private Fad fad;
    Medarbejder medarbejder;

    @BeforeEach
    public void setUp() {
        fad = new Fad("Fadpusheren fra Italien", "Italien", "Exsherry", 250);
        LocalDate startDato = LocalDate.of(2024, 5, 1);
        LocalDate slutDato = LocalDate.of(2024, 5, 7);
        double mængde = 100.0;
        double alkoholprocent = 40.0;
        medarbejder = new Medarbejder("medarbejder");
        Maltbatch maltbatch = new Maltbatch("Byg", "Peters mark");

        destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder, maltbatch);
    }

    @Test
    public void testOpretDestillatAndel() {
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        DestillatAndel destillatAndel = destillat.opretDestillatAndel(50.0, påfyldning);

        assertEquals(1, destillat.getDestillatAndele().size());
        assertTrue(destillat.getDestillatAndele().contains(destillatAndel));
        assertEquals(50.0, destillatAndel.getMængde());
        assertEquals(påfyldning, destillatAndel.getPåfyldning());
        assertEquals(destillat, destillatAndel.getDestillat());
    }

    @Test
    public void testRemoveDestillatAndel() {
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        DestillatAndel destillatAndel = destillat.opretDestillatAndel(50.0, påfyldning);

        assertEquals(1, destillat.getDestillatAndele().size());

        destillat.removeDestillatAndel(destillatAndel);
        assertEquals(0, destillat.getDestillatAndele().size());
        assertFalse(destillat.getDestillatAndele().contains(destillatAndel));
    }

    @Test
    public void testGetNewMake() {
        assertEquals("New make 1", destillat.getNewMake());

        destillat.setRygemateriale("P");
        assertEquals("New make 1P", destillat.getNewMake());
    }

    @Test
    public void testMængdeTilbage() {
        assertEquals(100.0, destillat.mængdeTilbage());

        destillat.opretDestillatAndel(50.0, new Påfyldning(fad, medarbejder));
        assertEquals(50.0, destillat.mængdeTilbage());

        destillat.opretDestillatAndel(30.0, new Påfyldning(fad, medarbejder));
        assertEquals(20.0, destillat.mængdeTilbage());

        destillat.opretDestillatAndel(20.0, new Påfyldning(fad, medarbejder));
        assertEquals(0.0, destillat.mængdeTilbage());
    }

    @Test
    public void testErFordelt() {
        assertFalse(destillat.erFordelt());
        destillat.opretDestillatAndel(100.0, new Påfyldning(fad, medarbejder));
        assertTrue(destillat.erFordelt());
    }

}