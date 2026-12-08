import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.time.LocalDate;
import model.Osoba;
import model.*;
import static org.junit.jupiter.api.Assertions.*;

class OsobaTest {

    // 1. Provjera da je osoba ispravno kreirana
    @Test
    void testOsobaIspravnoKreirana() {
        Osoba osoba = new Osoba(1, "John", "Doe", "Some Address",
                LocalDate.of(1995, 1, 15), "1501995123456", Uloga.STUDENT);

        assertEquals(1, osoba.getId());
        assertEquals("John", osoba.getIme());
        assertEquals("Doe", osoba.getPrezime());
        assertEquals(Uloga.STUDENT, osoba.getUloga());
        assertTrue(osoba.imaPravoNaStipendiju());
    }

    // 2. Provjera da neispravno ime (prekratko) baca izuzetak
    @Test
    void testImeNeispravno() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Osoba(1, "A", "Doe", "Address",
                    LocalDate.of(1995, 1, 15), "1501995123456", Uloga.STUDENT);
        });
    }

    // 3. Provjera da matični broj nema ispravnu dužinu (npr. kraći od 13)
    @Test
    void testMaticniBrojNemaIspravnuDuzinu() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Osoba(1, "John", "Doe", "Address",
                    LocalDate.of(1995, 1, 15), "12345", Uloga.STUDENT);
        });
    }

    // 4. Provjera da matični broj nije podudaran sa datumom rođenja
    @Test
    void testMaticniBrojNijePodudaranSaDatumom() {
        assertThrows(IllegalArgumentException.class, () -> {
            // Datum je 15.01.1995., ali JMBG pocinje sa 2005980...
            new Osoba(1, "John", "Doe", "Address",
                    LocalDate.of(1995, 1, 15), "2005980444444", Uloga.STUDENT);
        });
    }

    // 5. Provjera da neispravna putanja do tekstualne datoteke baca IOException
    @Test
    void testNeispravnaPutanjaDoTekstualneDatoteke() {
        assertThrows(IOException.class, () -> {
            Osoba.ucitajOsobeIzTxtDatoteke("src/data/nepostojeca_datoteka.txt");
        });
    }
}

