package application.model;

import javafx.scene.control.cell.PropertyValueFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DestillatAndelTest {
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
    void tilføjMængde() {
        //Tilføj 10 liter
        double expected = 30;
        destillatAndel.tilføjMængde(10);
        double actual = destillatAndel.getMængde();
        assertEquals(expected, actual);

        //Tilføj 0 liter (Tjek for fejl)
        destillatAndel.tilføjMængde(0);
        assertEquals(expected, actual);
    }

    @Test
    void testAbv(){
        double actual = destillatAndel.abv();
        double expected = 0.6;
        assertEquals(expected,actual);

    }
}