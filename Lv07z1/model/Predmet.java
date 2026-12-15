package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Predmet {
    private String naziv;
    private Double ects;

    public Predmet() {
    }

    public Predmet(String naziv, Double ects) {
        setNaziv(naziv);
        setEcts(ects);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().length() < 5 || naziv.trim().length() > 100) {
            throw new IllegalArgumentException("Naziv predmeta mora imati izmedju 5 i 100 znakova!");
        }
        this.naziv = naziv;
    }

    public Double getEcts() {
        return ects;
    }

    public void setEcts(Double ects) {
        if (ects == null || ects < 5.0 || ects > 20.0) {
            throw new IllegalArgumentException("ECTS krediti moraju imati vrijednost izmedju 5.0 i 20.0!");
        }

        double decimalniDio = ects - Math.floor(ects);
        if (Math.abs(decimalniDio - 0.0) > 0.001 && Math.abs(decimalniDio - 0.5) > 0.001) {
            throw new IllegalArgumentException("Prva decimala ECTS kredita mora biti 0 ili 5 (npr. 5.0 ili 7.5)!");
        }
        this.ects = ects;
    }
    
    public static List<Predmet> ucitajPredmeteIzTxtDatoteke(String putanjaDoDatoteke) throws IOException {
        List<Predmet> predmeti = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(putanjaDoDatoteke))) {
            String linija;
            while ((linija = reader.readLine()) != null) {
                if (linija.trim().isEmpty()) continue;
                String[] polja = linija.split(",");
                if (polja.length == 2) {
                    String naziv = polja[0].trim();
                    Double ects = Double.parseDouble(polja[1].trim());
                    predmeti.add(new Predmet(naziv, ects));
                }
            }
        }
        return predmeti;
    }

    @Override
    public String toString() {
        return "Predmet{" +
                "naziv='" + naziv + '\'' +
                ", ects=" + ects +
                '}';
    }
}

