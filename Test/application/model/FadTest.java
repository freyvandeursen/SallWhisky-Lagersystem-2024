package application.model;

import application.controller.Controller;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FadTest {

    @Test
    void pladsTilbage() {
        //Tomt fad, som jo har den fulde størrelse af fadet tilbage
        Fad testfad = new Fad("Barrels", "Spanien", "Cherry", 30);
        double expected = 30;
        double actual = testfad.pladsTilbage();
        assertEquals(expected,actual);
    }
    @Test
    void pladsTilbage2() {
        //Fad der har 10 liter tilbage efter 20 liters påfyldning
        Fad testfad = new Fad("Barrels", "Spanien", "Cherry", 30);
        Medarbejder dennis = new Medarbejder("Dennis");
        Maltbatch testbatch = new Maltbatch("Byg", "Peters mark");
        Destillat testdestil = new Destillat(LocalDate.of(2021,05,13), LocalDate.of(2024, 05,13), 30, 60, dennis, testbatch);
        Controller.opretPåfyldning(testfad, testdestil, dennis,20);
        double expected = 10;
        double actual = testfad.pladsTilbage();
        assertEquals(expected,actual);
    }
    @Test
    void pladsTilbage3() {
        //Fad der har 0 liter tilbage
        Fad testfad = new Fad("Barrels", "Spanien", "Cherry", 30);
        Medarbejder dennis = new Medarbejder("Dennis");
        Maltbatch testbatch = new Maltbatch("Byg", "Peters mark");
        Destillat testdestil = new Destillat(LocalDate.of(2021,05,13), LocalDate.of(2024, 05,13), 30, 60, dennis, testbatch);
        Controller.opretPåfyldning(testfad, testdestil, dennis,30);
        double expected = 0;
        double actual = testfad.pladsTilbage();
        assertEquals(expected,actual);
    }
}
