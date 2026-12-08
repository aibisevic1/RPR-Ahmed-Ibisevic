import org.junit.jupiter.api.Test;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PredmetTest {

    @Test
    void testPredmetIspravnoKreiran() {
        Predmet p = new Predmet("Razvoj programskih rjesenja", 6.0);
        assertEquals("Razvoj programskih rjesenja", p.getNaziv());
        assertEquals(6.0, p.getEcts());
    }

    @Test
    void testNazivPrekratak() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Predmet("RPR", 6.0); // Znakova < 5
        });
    }

    @Test
    void testEctsManiOdPet() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Predmet("Matematika 1", 4.5); // ECTS < 5.0
        });
    }

    @Test
    void testEctsVeciOdDvadeset() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Predmet("Matematika 1", 22.0); // ECTS > 20.0
        });
    }

    @Test
    void testEctsNeispravnaDecimala() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Predmet("Matematika 1", 8.2); // Decimala nije .0 niti .5
        });
    }

    @Test
    void testEctsIspravneDecimale() {
        assertDoesNotThrow(() -> {
            new Predmet("Matematika 1", 7.5);
            new Predmet("Fizika 1", 6.0);
        });
    }

    @Test
    void testNeispravnaPutanjaTxtDatoteke() {
        assertThrows(IOException.class, () -> {
            Predmet.ucitajPredmeteIzTxtDatoteke("src/data/nepostojeci_predmeti.txt");
        });
    }
}