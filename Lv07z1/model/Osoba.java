package com.example.lv07.model;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Osoba {
    private IntegerProperty id;
    private StringProperty ime;
    private StringProperty prezime;
    private StringProperty adresa;
    private ObjectProperty<LocalDate> datumRodjenja;
    private StringProperty maticniBroj;
    private ObjectProperty<Uloga> uloga;

    public Osoba(Integer id, String ime, String prezime, String adresa,
                 LocalDate datumRodjenja, String maticniBroj, Uloga uloga) {
        this.id = new SimpleIntegerProperty(id);
        this.ime = new SimpleStringProperty();
        this.prezime = new SimpleStringProperty(prezime);
        this.adresa = new SimpleStringProperty(adresa);
        this.datumRodjenja = new SimpleObjectProperty<>(datumRodjenja);
        this.maticniBroj = new SimpleStringProperty();
        this.uloga = new SimpleObjectProperty<>(uloga);

        setIme(ime);
        setMaticniBroj(maticniBroj);
    }

    public Integer getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public void setId(Integer id) {
        this.id.set(id);
    }

    public String getIme() {
        return ime.get();
    }

    public StringProperty imeProperty() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().length() < 2 || ime.trim().length() > 50) {
            throw new IllegalArgumentException("Ime mora imati izmedju 2 i 50 znakova.");
        }
        this.ime.set(ime);
    }

    public String getPrezime() {
        return prezime.get();
    }

    public StringProperty prezimeProperty() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime.set(prezime);
    }

    public String getAdresa() {
        return adresa.get();
    }

    public StringProperty adresaProperty() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa.set(adresa);
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja.get();
    }

    public ObjectProperty<LocalDate> datumRodjenjaProperty() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(LocalDate datumRodjenja) {
        this.datumRodjenja.set(datumRodjenja);
    }

    public String getMaticniBroj() {
        return maticniBroj.get();
    }

    public StringProperty maticniBrojProperty() {
        return maticniBroj;
    }

    public void setMaticniBroj(String maticniBroj) {
        if (maticniBroj == null || maticniBroj.trim().isEmpty() || maticniBroj.length() != 13) {
            throw new IllegalArgumentException("Maticni broj mora imati tacno 13 karaktera!");
        } else if (!provjeriMaticniBroj(maticniBroj)) {
            throw new IllegalArgumentException("Maticni broj se ne poklapa sa datumom rodjenja!");
        }
        this.maticniBroj.set(maticniBroj);
    }

    public Uloga getUloga() {
        return uloga.get();
    }

    public ObjectProperty<Uloga> ulogaProperty() {
        return uloga;
    }

    public void setUloga(Uloga uloga) {
        this.uloga.set(uloga);
    }

    public boolean provjeriMaticniBroj(String jmbg) {
        LocalDate datum = getDatumRodjenja();
        if (jmbg == null || jmbg.length() != 13 || datum == null) {
            return false;
        }
        try {
            int dan = Integer.parseInt(jmbg.substring(0, 2));
            int mjesec = Integer.parseInt(jmbg.substring(2, 4));
            int godinaHiljada = Integer.parseInt(jmbg.substring(4, 7));

            int godina = (godinaHiljada >= 900) ? (1000 + godinaHiljada) : (2000 + godinaHiljada);

            return datum.getDayOfMonth() == dan &&
                    datum.getMonthValue() == mjesec &&
                    datum.getYear() == godina;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Osoba{" +
                "id='" + getId() + '\'' +
                ", ime='" + getIme() + '\'' +
                ", prezime='" + getPrezime() + '\'' +
                ", adresa='" + getAdresa() + '\'' +
                ", datumRodjenja=" + getDatumRodjenja() +
                ", maticniBroj='" + getMaticniBroj() + '\'' +
                ", uloga=" + getUloga() +
                '}';
    }
}