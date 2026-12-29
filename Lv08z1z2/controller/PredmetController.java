package controller;

import model.Predmet;
import view.PredmetView;

import java.util.ArrayList;
import java.util.List;

public class PredmetController {
    private final PredmetView view;
    private final List<Predmet> predmeti = new ArrayList<>();

    public PredmetController(PredmetView view) {
        this.view = view;
        view.getDodajButton().setOnAction(event -> dodajPredmet());
    }

    public void dodajPredmet() {
        try {
            String naziv = view.getNaziv();
            String ectsTekst = view.getEcts().trim().replace(',', '.');
            double ects = Double.parseDouble(ectsTekst);
            Predmet predmet = new Predmet(naziv, ects);
            predmeti.add(predmet);
            view.ocistiPolja();
            view.setPoruka("Predmet je uspjesno dodan!");
            System.out.println("Svi predmeti:");
            for (Predmet p : predmeti) System.out.println(p);
        } catch (NumberFormatException e) {
            view.setPoruka("Greska: ECTS mora biti broj (npr. 6 ili 7.5).");
        } catch (IllegalArgumentException e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public List<Predmet> dajSvePredmete() {
        return new ArrayList<>(predmeti);
    }
}
