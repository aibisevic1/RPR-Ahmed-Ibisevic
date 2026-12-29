package controller;

import model.Predmet;
import model.PredmetModel;
import view.PredmetView;

import java.util.List;

public class PredmetController {
    private final PredmetView view;
    private final PredmetModel model;
    public PredmetController(PredmetView view){this(view,PredmetModel.getInstance());}
    public PredmetController(PredmetView view,PredmetModel model){this.view=view;this.model=model;view.getDodajButton().setOnAction(e->dodajPredmet());}
    public void dodajPredmet(){try{String tekst=view.getEcts().trim().replace(',','.');double ects=Double.parseDouble(tekst);String poruka=model.dodajPredmet(view.getNaziv(),ects);view.setPoruka(poruka);if(poruka.startsWith("Predmet je uspjesno"))view.ocistiPolja();for(Predmet p:model.dajSvePredmete())System.out.println(p);}catch(NumberFormatException e){view.setPoruka("Greska: ECTS mora biti broj (npr. 6 ili 7.5).");}}
    public List<Predmet> dajSvePredmete(){return List.copyOf(model.dajSvePredmete());}
    public Predmet dajPredmetPoId(Integer id){return model.dajPredmetPoId(id);}
    public String azurirajPredmet(Integer id,String naziv,Double ects){return model.azurirajPredmet(id,naziv,ects);}
    public String obrisiPredmetPoId(Integer id){return model.obrisiPredmetPoId(id);}
}
