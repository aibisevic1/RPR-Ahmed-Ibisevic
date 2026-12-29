package controller;

import model.Osoba;
import model.OsobaModel;
import view.OsobaView;

public class OsobaController {
    private OsobaModel model;
    private OsobaView view;

    public OsobaController(OsobaModel model, OsobaView view) {
        this.model = model;
        this.view = view;
    }

    public Osoba dajOsobuPoId(Integer id) {
        Osoba osoba = model.dajOsobuPoId(id);
        if (osoba != null) {
            view.setPoruka(osoba.toString());
        } else {
            view.setPoruka("Osoba nije pronadjena!");
        }
        return osoba;
    }

    public void azurirajIme(Integer id) {
        String rezultat = model.azurirajOsobu(id, view.getUlazniTekst(), null, null, null, null, null);
        view.setPoruka(rezultat);
    }

    public void dajOsobeIzTxtDatoteke(String putanjaDoDatoteke) {
        try {
            model.napuniPodatkeIzTxtDatoteke(putanjaDoDatoteke);
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void dajOsobeIzXmlDatoteke(String putanjaDoDatoteke) {
        try {
            model.napuniPodatkeIzXmlDatoteke(putanjaDoDatoteke);
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }
}