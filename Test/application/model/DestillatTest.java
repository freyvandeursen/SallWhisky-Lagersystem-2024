package application.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DestillatTest {
    private Destillat destillat;
    private Fad fad;
    Medarbejder medarbejder;
    private VæskePåFad væskePåFad;
    private Påfyldning påfyldning;
    private DestillatAndel destillatAndel;

    @BeforeEach
    public void setUp() {
        fad = new Fad("Fadpusheren fra Italien", "Italien", "Exsherry", 250);
        LocalDate startDato = LocalDate.of(2024, 5, 1);
        LocalDate slutDato = LocalDate.of(2024, 5, 7);
        double mængde = 100.0;
        double alkoholprocent = 40.0;
        medarbejder = new Medarbejder("medarbejder");
        Maltbatch maltbatch = new Maltbatch(new Korn("Vårbyg"), new Mark("Kvolbæk", "Lars"));

        destillat = new Destillat(startDato, slutDato, mængde, alkoholprocent, medarbejder, maltbatch);
        fad.opretVæskePåFad();

    }

    @Test
    public void testGetNewMake() {
        assertEquals("NM1", destillat.getNewMake());

        destillat.setRygemateriale(new RygeMatriale("Tørv", "moseby"));
        assertEquals("NM1P", destillat.getNewMake());
    }

    @Test
    public void testMængdeTilbage() {
        assertEquals(100.0, destillat.mængdeTilbage());

        destillat.opretDestillatAndel(50.0, fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder));
        assertEquals(50.0, destillat.mængdeTilbage());

        destillat.opretDestillatAndel(30.0, fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder));
        assertEquals(20.0, destillat.mængdeTilbage());

        destillat.opretDestillatAndel(20.0, fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder));
        assertEquals(0.0, destillat.mængdeTilbage());
    }

    @Test
    public void testErFordelt() {
        assertFalse(destillat.erFordelt());
        destillat.opretDestillatAndel(100.0, new Påfyldning(fad, medarbejder, fad.nuværendeVæskePåFad()));
        assertTrue(destillat.erFordelt());
    }

}