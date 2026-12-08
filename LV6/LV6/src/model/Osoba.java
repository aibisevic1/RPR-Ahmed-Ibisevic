package model;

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
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Osoba {
    private Integer id;
    private String ime;
    private String prezime;
    private String adresa;
    private LocalDate datumRodjenja;
    private String maticniBroj;
    private Uloga uloga;

    public Osoba() {
    }

    public Osoba(Integer id, String ime, String prezime, String adresa,
                 LocalDate datumRodjenja, String maticniBroj, Uloga uloga) {
        setId(id);
        setIme(ime);
        setPrezime(prezime);
        setAdresa(adresa);
        setDatumRodjenja(datumRodjenja);
        setMaticniBroj(maticniBroj);
        setUloga(uloga);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().length() < 2 || ime.trim().length() > 50) {
            throw new IllegalArgumentException("Ime mora imati izmedju 2 i 50 znakova.");
        }
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(LocalDate datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public String getMaticniBroj() {
        return maticniBroj;
    }

    public void setMaticniBroj(String maticniBroj) {
        if (maticniBroj == null || maticniBroj.trim().isEmpty() || maticniBroj.length() != 13) {
            throw new IllegalArgumentException("Maticni broj mora imati tacno 13 karaktera!");
        } else if (!provjeriMaticniBroj(maticniBroj)) {
            throw new IllegalArgumentException("Maticni broj se ne poklapa sa datumom rodjenja!");
        }
        this.maticniBroj = maticniBroj;
    }

    public Uloga getUloga() {
        return uloga;
    }

    public void setUloga(Uloga uloga) {
        this.uloga = uloga;
    }

    public boolean provjeriMaticniBroj(String jmbg) {
        if (jmbg == null || jmbg.length() != 13 || datumRodjenja == null) {
            return false;
        }
        try {
            int dan = Integer.parseInt(jmbg.substring(0, 2));
            int mjesec = Integer.parseInt(jmbg.substring(2, 4));
            int godinaHiljada = Integer.parseInt(jmbg.substring(4, 7));

            int godina = (godinaHiljada >= 900) ? (1000 + godinaHiljada) : (2000 + godinaHiljada);

            return datumRodjenja.getDayOfMonth() == dan &&
                    datumRodjenja.getMonthValue() == mjesec &&
                    datumRodjenja.getYear() == godina;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean mozeUcestvovatiUProjektu(boolean voditeljProjekta) {
        return this.uloga == Uloga.NASTAVNO_OSOBLJE || (!voditeljProjekta && this.uloga == Uloga.STUDENT);
    }

    public boolean imaPravoNaStipendiju() {
        return this.uloga == Uloga.STUDENT;
    }

    public static List<Osoba> ucitajOsobeIzTxtDatoteke(String putanjaDoDatoteke) throws IOException {
        List<Osoba> osobe = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(putanjaDoDatoteke))) {
            String linija;
            while ((linija = reader.readLine()) != null) {
                if (linija.trim().isEmpty()) continue;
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
        return osobe;
    }

    // Staticko ucitavanje iz XML datoteke
    public static List<Osoba> ucitajOsobeIzXmlDatoteke(String putanjaDoDatoteke) throws Exception {
        List<Osoba> osobe = new ArrayList<>();
        File xmlDatoteka = new File(putanjaDoDatoteke);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(xmlDatoteka);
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
        return osobe;
    }

    @Override
    public String toString() {
        return "Osoba{" +
                "id=" + id +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", adresa='" + adresa + '\'' +
                ", datumRodjenja=" + datumRodjenja +
                ", maticniBroj='" + maticniBroj + '\'' +
                ", uloga=" + uloga +
                '}';
    }
}

