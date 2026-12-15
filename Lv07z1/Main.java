import model.*;
import view.*;
import controller.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Osoba osoba = new Osoba(1, "Neko", "Nekic", "Neka adresa",
                LocalDate.of(1997, 9, 25), "2509997123456", Uloga.STUDENT);
        System.out.println("Osoba ima pravo na stipendiju: " + osoba.imaPravoNaStipendiju());

        OsobaView osobaView = new OsobaView();
        OsobaController osobaController = new OsobaController(osoba, osobaView);

        osobaView.setUlazniTekst("Novo ime");
        osobaController.azurirajIme();
        System.out.println("1) View ispisuje: " + osobaView.getPoruka());

        osobaController.dajOsobeIzTxtDatoteke("src/data/osobe.txt");
        System.out.println("2) View ispisuje:\n" + osobaView.getPoruka());
        Predmet predmet = new Predmet("Razvoj programskih rjesenja", 6.0);
        PredmetView predmetView = new PredmetView();
        PredmetController predmetController = new PredmetController(predmet, predmetView);

        predmetView.setUlazniTekst("Napredne Java Tehnologije");
        predmetController.azurirajNaziv();
        System.out.println("1) View ispisuje: " + predmetView.getPoruka());

        predmetView.setUlazniTekst("7.5");
        predmetController.azurirajEcts();
        System.out.println("2) View ispisuje: " + predmetView.getPoruka());

        predmetController.dajPredmeteIzTxtDatoteke("src/data/predmeti.txt");
        System.out.println("3) View ispisuje:\n" + predmetView.getPoruka());
    }
}
