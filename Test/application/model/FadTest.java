package application.model;

import application.controller.Controller;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

class FadTest {


    private Fad fad;
    private Medarbejder medarbejder;
    private Maltbatch maltbatch;
    private Destillat destillat;

    @BeforeEach
    public void setUp() {
        fad = new Fad("Barrels", "Spanien", "Cherry", 30);
        medarbejder = new Medarbejder("Dennis");
        maltbatch = new Maltbatch("Byg", "Peters mark");
        destillat = new Destillat(LocalDate.of(2021, 05, 13), LocalDate.of(2024, 05, 13), 30, 60, medarbejder, maltbatch);
    }

    @Test
    public void testPladsTilbage() {
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        påfyldning.addDestillatAndel(new DestillatAndel(5, påfyldning, destillat));
        påfyldning.addDestillatAndel(new DestillatAndel(5, påfyldning, destillat));
        påfyldning.addDestillatAndel(new DestillatAndel(5, påfyldning, destillat));
        DestillatAndel destillatAndel = new DestillatAndel(10, påfyldning, destillat);
        assertEquals(5, fad.pladsTilbage());
        assertEquals(destillatAndel, påfyldning.getDestillatAndele().getLast());
    }

    @Test
    public void testOpretPåfyldning() {
        // Act
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        // Assert
        assertNotNull(påfyldning);
        assertEquals(fad, påfyldning.getFad());
        assertEquals(medarbejder, påfyldning.getMedarbejder());
    }

    @Test
    public void testRemovePåfyldning() {
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        assertEquals(påfyldning, fad.sidstePåfyldning());
        fad.removePåfyldning(påfyldning);
        assertTrue(fad.getPåfyldninger().isEmpty());
    }

    @Test
    public void testFjernDestillatAndelFraPåfyldning() {
        //Act
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        DestillatAndel destillatAndel = new DestillatAndel(5, påfyldning, destillat);
        påfyldning.addDestillatAndel(destillatAndel);
        fad.fjernDestillatAndelFraPåfyldning(destillatAndel);
        //Assert
        assertTrue(påfyldning.getDestillatAndele().isEmpty());
    }

    @Test
    public void testDagensPåfyldning() {
        //Act
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        assertEquals(påfyldning, fad.dagensPåfyldning());
    }

    @Test
    public void testTilføjKommentarTilPåfyldning() {
        // Arrange
        Påfyldning påfyldning = fad.opretPåfyldning(medarbejder);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String expected = "Påfyldning Oprettet kl: " + LocalTime.now().format(dateTimeFormatter) + " d. " + LocalDate.now() + " Påfylder: " + medarbejder.getNavn() + "\n" + "God kvalitet\n";
        // Act
        fad.tilføjKommentarTilPåfyldning("God kvalitet", medarbejder);
        // Assert
        assertEquals(expected, påfyldning.getKommentar());
    }

    @Test
    public void testErLedig() {
        assertTrue(fad.erLedig());
    }
}
