package com.example.lv07.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;

public class OsobaModel {
    private ObservableList<Osoba> osobe;

    public OsobaModel() {
        osobe = FXCollections.observableArrayList();
    }

    public String dodajOsobu(Integer id, String ime, String prezime, String adresa,
                             LocalDate datumRodjenja, String maticniBroj, Uloga uloga) {
        try {
            Osoba newOsoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga);
            osobe.add(newOsoba);
            return "Osoba je uspjesno dodana!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    public ObservableList<Osoba> dajSveOsobe() {
        return osobe;
    }

    public Osoba dajOsobuPoId(Integer id) {
        for (Osoba osoba : osobe) {
            if (osoba.getId() != null && osoba.getId().equals(id)) {
                return osoba;
            }
        }
        return null;
    }

    public String azurirajOsobu(Integer id, String novoIme, String novoPrezime, String novaAdresa,
                                LocalDate noviDatumRodjenja, String noviMaticniBroj, Uloga novaUloga) {
        Osoba trazenaOsoba = dajOsobuPoId(id);
        if (trazenaOsoba != null) {
            try {
                if (novoIme != null) {
                    trazenaOsoba.setIme(novoIme);
                }
                if (novoPrezime != null) {
                    trazenaOsoba.setPrezime(novoPrezime);
                }
                if (novaAdresa != null) {
                    trazenaOsoba.setAdresa(novaAdresa);
                }
                if (noviDatumRodjenja != null) {
                    trazenaOsoba.setDatumRodjenja(noviDatumRodjenja);
                }
                if (noviMaticniBroj != null) {
                    trazenaOsoba.setMaticniBroj(noviMaticniBroj);
                }
                if (novaUloga != null) {
                    trazenaOsoba.setUloga(novaUloga);
                }
                return "Osoba je uspjesno azurirana!";
            } catch (IllegalArgumentException e) {
                return e.getMessage();
            }
        }
        return "Osoba nije pronadjena!";
    }

    public String obrisiOsobu(Integer id) {
        boolean obrisano = osobe.removeIf(osoba -> osoba.getId() != null && osoba.getId().equals(id));
        if (obrisano) {
            return "Osoba je uspjesno obrisana!";
        }
        return "Osoba nije pronadjena!";
    }

    public void napuni() {
        osobe.add(new Osoba(1, "Neko", "Nekic", "Neka adresa",
                LocalDate.of(1997, 9, 25), "2509997123456", Uloga.STUDENT));
        osobe.add(new Osoba(2, "Neko 2", "Nekic 2", "Neka adresa 2",
                LocalDate.of(1997, 9, 25), "2509997123456", Uloga.NASTAVNO_OSOBLJE));
    }

    public void napuniPodatkeIzTxtDatoteke(String putanjaDoDatoteke) throws IOException {
        osobe = FXCollections.observableArrayList();
        try (BufferedReader reader = new BufferedReader(new FileReader(putanjaDoDatoteke))) {
            String linija;
            while ((linija = reader.readLine()) != null) {
                String[] polja = linija.split(",");
                if (polja.length == 7) {
                    Integer id = Integer.parseInt(polja[0].trim());
                    String ime = polja[1].trim();
                    String prezime = polja[2].trim();
                    String adresa = polja[3].trim();
                    LocalDate datumRodjenja = LocalDate.parse(polja[4].trim());
                    String maticniBroj = polja[5].trim();
                    Uloga uloga = Uloga.valueOf(polja[6].trim().toUpperCase());
                    Osoba osoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga);
                    osobe.add(osoba);
                }
            }
        }
    }

    public void napuniPodatkeIzXmlDatoteke(String putanjaDoDatoteke) throws Exception {
        osobe = FXCollections.observableArrayList();
        File xmlFile = new File(putanjaDoDatoteke);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(xmlFile);
        doc.getDocumentElement().normalize();
        NodeList listaCvorova = doc.getElementsByTagName("osoba");
        for (int i = 0; i < listaCvorova.getLength(); i++) {
            Node cvor = listaCvorova.item(i);
            if (cvor.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) cvor;
                Integer id = Integer.parseInt(element.getElementsByTagName("id").item(0).getTextContent());
                String ime = element.getElementsByTagName("ime").item(0).getTextContent();
                String prezime = element.getElementsByTagName("prezime").item(0).getTextContent();
                String adresa = element.getElementsByTagName("adresa").item(0).getTextContent();
                LocalDate datumRodjenja = LocalDate.parse(element.getElementsByTagName("datumRodjenja").item(0).getTextContent());
                String maticniBroj = element.getElementsByTagName("maticniBroj").item(0).getTextContent();
                Uloga uloga = Uloga.valueOf(element.getElementsByTagName("uloga").item(0).getTextContent().toUpperCase());
                Osoba osoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga);
                osobe.add(osoba);
            }
        }
    }
}