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
        væskePåFad = fad.opretVæskePåFad();
        påfyldning = væskePåFad.opretPåfyldning(medarbejder);

    }

    @Test
    public void testGetNewMake() {
        String newMake = destillat.getNewMake();
        assertEquals("NM1", newMake);

        destillat.setRygemateriale(new RygeMatriale("Tørv", "moseby"));
        newMake = destillat.getNewMake();
        assertEquals("NM1P", newMake);
    }

    @Test
    public void testMængdeTilbage() {
        double actual = destillat.mængdeTilbage();
        assertEquals(100.0, actual);

        destillat.opretDestillatAndel(50.0, fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder));
        actual = destillat.mængdeTilbage();
        assertEquals(50.0, actual);

        destillat.opretDestillatAndel(30.0, fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder));
        actual = destillat.mængdeTilbage();
        assertEquals(20.0, actual);

        destillat.opretDestillatAndel(20.0, fad.nuværendeVæskePåFad().opretPåfyldning(medarbejder));
        actual = destillat.mængdeTilbage();
        assertEquals(0.0, actual);
    }

    @Test
    public void testErFordelt() {
        boolean condition = destillat.erFordelt();
        assertFalse(condition);
        destillat.opretDestillatAndel(100.0, new Påfyldning(fad, medarbejder, fad.nuværendeVæskePåFad()));
        condition = destillat.erFordelt();
        assertTrue(condition);
    }

    @Test
    void opretDestillatAndel() {
        DestillatAndel destillatAndel = destillat.opretDestillatAndel(20, påfyldning);

        assertEquals(destillat, destillatAndel.getDestillat());
        assertEquals(påfyldning, destillatAndel.getPåfyldning());
        assertEquals(20, destillatAndel.getMængde());
    }

    @Test
    void addDestillatAndel() {
        int expected = 1;

        DestillatAndel nyAndel = new DestillatAndel(20, påfyldning, destillat);
        destillat.addDestillatAndel(nyAndel);

        assertEquals(expected, destillat.getDestillatAndele().size());
        assertEquals(destillat,nyAndel.getDestillat());
        assertEquals(påfyldning,nyAndel.getPåfyldning());
        assertEquals(20,nyAndel.getMængde());

        DestillatAndel nyAndelMedSammeDestillat = new DestillatAndel(20, påfyldning, destillat);
        destillat.addDestillatAndel(nyAndelMedSammeDestillat);

        assertEquals(expected, destillat.getDestillatAndele().size());
        assertEquals(40,nyAndel.getMængde());
    }

    @Test
    void removeDestillatAndel() {
        DestillatAndel destillatAndel = destillat.opretDestillatAndel(20, påfyldning);

        assertEquals(1, destillat.getDestillatAndele().size());

        destillat.removeDestillatAndel(destillatAndel);

        assertEquals(0, destillat.getDestillatAndele().size());
    }

}