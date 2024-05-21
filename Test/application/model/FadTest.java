package application.model;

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
    private VæskePåFad væskePåFad;
    private Påfyldning påfyldning;
    private RygeMatriale rygeMatriale;
    private DestillatAndel destillatAndel;

    @BeforeEach
    public void setUp() {
        fad = new Fad("Barrels", "Spanien", "Cherry", 30);
        medarbejder = new Medarbejder("Dennis");
        maltbatch = new Maltbatch(new Korn("Vårbyg"), new Mark("Kvolbæk", "Lars"));
        destillat = new Destillat(LocalDate.of(2021, 05, 13), LocalDate.of(2024, 05, 13), 30, 60, medarbejder, maltbatch);
        væskePåFad = new VæskePåFad(fad);
        påfyldning = new Påfyldning(fad,medarbejder,væskePåFad);
        destillatAndel = new DestillatAndel(10,påfyldning,destillat);
        fad.opretVæskePåFad();

    }

    @Test
    public void testErLedig() {
        assertTrue(fad.erLedig());
    }
}
