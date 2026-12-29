import controller.OsobaController;
import model.Osoba;
import model.OsobaModel;
import model.Predmet;
import model.Uloga;
import view.OsobaView;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Osoba osoba = new Osoba(1, "Neko", "Nekic", "Neka adresa",
                LocalDate.of(1997, 9, 25), "2509997123456", Uloga.STUDENT);
        System.out.println("Osoba: " + osoba);

        OsobaModel osobaModel = new OsobaModel();
        osobaModel.dodajOsobu(1, "Neko", "Nekic", "Neka adresa",
                LocalDate.of(1997, 9, 25), "2509997123456", Uloga.STUDENT);
        OsobaView osobaView = new OsobaView();
        OsobaController osobaController = new OsobaController(osobaModel, osobaView);
        osobaView.setUlazniTekst("Novo ime");
        osobaController.azurirajIme(1);
        System.out.println(osobaView.getPoruka());

        Predmet predmet = new Predmet("Razvoj programskih rjesenja", 6.0);
        System.out.println("Predmet: " + predmet);
    }
}
