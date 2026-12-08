package controller;

import model.Predmet;
import view.PredmetView;
import java.util.List;

public class PredmetController {
    private Predmet model;
    private PredmetView view;

    public PredmetController(Predmet model, PredmetView view) {
        this.model = model;
        this.view = view;
    }

    public void azurirajNaziv() {
        try {
            model.setNaziv(view.getUlazniTekst());
            view.setPoruka("Naziv predmeta je uspjesno azurirano!");
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void azurirajEcts() {
        try {
            Double noviEcts = Double.parseDouble(view.getUlazniTekst());
            model.setEcts(noviEcts);
            view.setPoruka("ECTS krediti su uspjesno azurirani!");
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void dajPredmeteIzTxtDatoteke(String filePath) {
        try {
            List<Predmet> predmeti = Predmet.ucitajPredmeteIzTxtDatoteke(filePath);
            StringBuilder sb = new StringBuilder("Predmeti ucitani iz txt datoteke su:\n");
            for (Predmet p : predmeti) {
                sb.append(p.toString()).append("\n");
            }
            view.setPoruka(sb.toString());
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }
}

