package controller;
import view.OsobaView;
import model.Osoba;
import java.util.List;

public class OsobaController {
    private Osoba model;
    private OsobaView view;

    public OsobaController(Osoba model, OsobaView view) {
        this.model = model;
        this.view = view;
    }

    public void azurirajIme() {
        try {
            model.setIme(view.getUlazniTekst());
            view.setPoruka("Ime je uspjesno azurirano!");
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void dajOsobeIzTxtDatoteke(String filePath) {
        try {
            List<Osoba> osobe = Osoba.ucitajOsobeIzTxtDatoteke(filePath);
            StringBuilder sb = new StringBuilder("Osobe ucitane iz txt datoteke su:\n");
            for (Osoba o : osobe) {
                sb.append(o.toString()).append("\n");
            }
            view.setPoruka(sb.toString());
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void dajOsobeIzXmlDatoteke(String filePath) {
        try {
            List<Osoba> osobe = Osoba.ucitajOsobeIzXmlDatoteke(filePath);
            StringBuilder sb = new StringBuilder("Osobe ucitane iz xml datoteke su:\n");
            for (Osoba o : osobe) {
                sb.append(o.toString()).append("\n");
            }
            view.setPoruka(sb.toString());
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }
}

