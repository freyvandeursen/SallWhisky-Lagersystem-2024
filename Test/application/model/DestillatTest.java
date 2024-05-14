package application.model;

import application.controller.Controller;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DestillatTest {

    @Test
    void mængdeTilbage() {
        // Et destillat der ikke er taget noget fra
        Medarbejder dennis = new Medarbejder("Dennis");
        Maltbatch testbatch = new Maltbatch("Byg", "Peters mark");
        Destillat testdestil = new Destillat(LocalDate.of(2021,05,13), LocalDate.of(2024, 05,13), 20, 60, dennis, testbatch);
        double actual = testdestil.mængdeTilbage();
        double expected = 20;
        assertEquals(expected, actual);
    }
    @Test
    void mængdeTilbage2() {
        // Et destillat der er taget 10 liter fra en 20 liter dstillat
        Medarbejder dennis = new Medarbejder("Dennis");
        Maltbatch testbatch = new Maltbatch("Byg", "Peters mark");
        Fad testfad = new Fad("Barrels", "Spanien", "Cherry", 30);
        Destillat testdestil = new Destillat(LocalDate.of(2021,05,13), LocalDate.of(2024, 05,13), 20, 60, dennis, testbatch);
        Controller.opretPåfyldning(testfad, testdestil, dennis, 10);
        double actual = testdestil.mængdeTilbage();
        double expected = 10;
        assertEquals(expected, actual);
    }
    @Test
    void mængdeTilbage3() {
        // Et destillat der er tømt
        Medarbejder dennis = new Medarbejder("Dennis");
        Maltbatch testbatch = new Maltbatch("Byg", "Peters mark");
        Fad testfad = new Fad("Barrels", "Spanien", "Cherry", 30);
        Destillat testdestil = new Destillat(LocalDate.of(2021,05,13), LocalDate.of(2024, 05,13), 20, 60, dennis, testbatch);
        Controller.opretPåfyldning(testfad, testdestil, dennis, 20);
        double actual = testdestil.mængdeTilbage();
        double expected = 0;
        assertEquals(expected, actual);
    }
}