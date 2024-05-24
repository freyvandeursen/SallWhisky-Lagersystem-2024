package application.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PåfyldningTest {

    private Påfyldning påfyldning;
    private Fad fad;
    private Medarbejder medarbejder;
    private Maltbatch maltbatch;
    private Destillat destillat;
    private VæskePåFad væskePåFad;
    private DestillatAndel destillatAndel;

    @BeforeEach
    public void setUp() {
        medarbejder = new Medarbejder("Dennis");
        maltbatch = new Maltbatch(new Korn("Vårbyg"), new Mark("Kvolbæk", "Lars"));
        destillat = new Destillat(LocalDate.of(2021, 05, 13), LocalDate.of(2024, 05, 13), 30, 60, medarbejder, maltbatch);
        fad = new Fad("Barrels", "Spanien", "Cherry", 30);
        væskePåFad = new VæskePåFad(fad);
        påfyldning = new Påfyldning(fad,medarbejder,væskePåFad);

    }

    @Test
    public void testRemoveDestillatAndel() {
        //Arrange
        DestillatAndel destillatAndel = new DestillatAndel(50.0, påfyldning, destillat);
        //Act
        påfyldning.removeDestillatAndel(destillatAndel);
        List<DestillatAndel> destillatAndele = påfyldning.getDestillatAndele();
        //Assert
        assertFalse(destillatAndele.contains(destillatAndel));
        assertEquals(0, destillatAndele.size());
    }

    @Test
    public void testMængdePåfyldt() {
        DestillatAndel destillatAndel1 = new DestillatAndel(50.0, påfyldning, destillat);
        DestillatAndel destillatAndel2 = new DestillatAndel(30.0, påfyldning, destillat);

        assertEquals(80.0, påfyldning.mængdePåfyldt());
    }

    @Test
    public void testTilføjKommentar() {
        påfyldning.tilføjKommentar("Test kommentar", medarbejder);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String expected = "Påfyldning Oprettet kl: " + LocalTime.now().format(dateTimeFormatter) +
                " \nd. " + LocalDate.now() + " \nPåfylder: " + medarbejder.getNavn() + "\n" + "Test kommentar\n";

        assertEquals(expected, påfyldning.getKommentar());
    }

    @Test
    void testAbv() {
        destillatAndel = new DestillatAndel(30,påfyldning,destillat);
        påfyldning.addDestillatAndel(destillatAndel);
        double actual = påfyldning.abv();
        double expected = 0.6;
        assertEquals(expected,actual);
    }
}