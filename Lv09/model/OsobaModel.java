package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;
import java.time.LocalDate;

public class OsobaModel {
    private static final OsobaModel INSTANCE = new OsobaModel();
    private final ObservableList<Osoba> osobe = FXCollections.observableArrayList();

    private OsobaModel() { Database.kreirajTabeleAkoNePostoje(); ucitajOsobeIzBaze(); }
    public static OsobaModel getInstance() { return INSTANCE; }

    private Connection connect() throws SQLException { return Database.connect(); }

    public void ucitajOsobeIzBaze() {
        osobe.clear();
        String sql = "SELECT * FROM Osoba ORDER BY id";
        try (Connection c=connect(); Statement s=c.createStatement(); ResultSet rs=s.executeQuery(sql)) {
            while (rs.next()) {
                String datum=rs.getString("datumRodjenja"), uloga=rs.getString("uloga");
                osobe.add(new Osoba(rs.getInt("id"), rs.getString("ime"), rs.getString("prezime"),
                    rs.getString("adresa"), datum == null ? null : LocalDate.parse(datum),
                    rs.getString("maticniBroj"), uloga == null ? Uloga.STUDENT : Uloga.valueOf(uloga)));
            }
        } catch (SQLException e) { throw new IllegalStateException("SQL greska: " + e.getMessage(), e); }
    }

    public ObservableList<Osoba> dajSveOsobe() { ucitajOsobeIzBaze(); return osobe; }

    public Osoba dajOsobuPoId(Integer id) {
        if (id == null) return null;
        String sql="SELECT * FROM Osoba WHERE id=?";
        try (Connection c=connect(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setInt(1,id); try(ResultSet rs=p.executeQuery()) {
                if (!rs.next()) return null;
                String datum=rs.getString("datumRodjenja"), uloga=rs.getString("uloga");
                return new Osoba(rs.getInt("id"),rs.getString("ime"),rs.getString("prezime"),rs.getString("adresa"),
                    datum==null?null:LocalDate.parse(datum),rs.getString("maticniBroj"),uloga==null?Uloga.STUDENT:Uloga.valueOf(uloga));
            }
        } catch(SQLException e) { throw new IllegalStateException("SQL greska: "+e.getMessage(),e); }
    }

    public String dodajOsobu(Integer id, String ime, String prezime, String adresa, LocalDate datum, String jmbg, Uloga uloga) {
        try {
            Osoba o=new Osoba(id,ime,prezime,adresa,datum,jmbg,uloga);
            String sql="INSERT INTO Osoba(id,ime,prezime,adresa,datumRodjenja,maticniBroj,uloga) VALUES(?,?,?,?,?,?,?)";
            try(Connection c=connect();PreparedStatement p=c.prepareStatement(sql)){
                p.setInt(1,o.getId());p.setString(2,o.getIme());p.setString(3,o.getPrezime());p.setString(4,o.getAdresa());
                p.setString(5,o.getDatumRodjenja()==null?null:o.getDatumRodjenja().toString());p.setString(6,o.getMaticniBroj());p.setString(7,o.getUloga().name());p.executeUpdate();
            }
            ucitajOsobeIzBaze(); return "Osoba je uspjesno dodana!";
        } catch(IllegalArgumentException | SQLException e){return e.getMessage();}
    }

    public String azurirajOsobu(Integer id, String novoIme, String novoPrezime, String novaAdresa, LocalDate noviDatum, String noviJmbg, Uloga novaUloga) {
        if (id == null || dajOsobuPoId(id)==null) return "Osoba nije pronadjena!";
        // Neispravno ime ili JMBG tretiraju se kao null, prema zahtjevu zadatka.
        if (novoIme != null && (novoIme.trim().length()<2 || novoIme.trim().length()>50)) novoIme=null;
        if (noviJmbg != null) {
            LocalDate datumZaProvjeru = noviDatum != null ? noviDatum : dajOsobuPoId(id).getDatumRodjenja();
            if (noviJmbg.length()!=13 || !poklapaSeSaDatumom(noviJmbg,datumZaProvjeru)) noviJmbg=null;
        }
        if (novoIme==null && novoPrezime==null && novaAdresa==null && noviDatum==null && noviJmbg==null && novaUloga==null)
            return "Nema ispravnih podataka za azuriranje.";
        StringBuilder sql=new StringBuilder("UPDATE Osoba SET ");
        java.util.List<Object> args=new java.util.ArrayList<>();
        dodajPolje(sql,args,"ime",novoIme); dodajPolje(sql,args,"prezime",novoPrezime); dodajPolje(sql,args,"adresa",novaAdresa);
        if(noviDatum!=null) dodajPolje(sql,args,"datumRodjenja",noviDatum.toString());
        dodajPolje(sql,args,"maticniBroj",noviJmbg); if(novaUloga!=null) dodajPolje(sql,args,"uloga",novaUloga.name());
        sql.setLength(sql.length()-2); sql.append(" WHERE id=?"); args.add(id);
        try(Connection c=connect();PreparedStatement p=c.prepareStatement(sql.toString())){
            for(int i=0;i<args.size();i++) p.setObject(i+1,args.get(i)); p.executeUpdate(); ucitajOsobeIzBaze();
            return "Osoba je uspjesno azurirana!";
        }catch(SQLException e){return e.getMessage();}
    }
    private static void dodajPolje(StringBuilder sql, java.util.List<Object> args,String kolona,Object vrijednost){if(vrijednost!=null){sql.append(kolona).append("=?, ");args.add(vrijednost);}}
    private static boolean poklapaSeSaDatumom(String j,LocalDate d){
        if(j==null||d==null||j.length()!=13)return false; try {int dan=Integer.parseInt(j.substring(0,2)),m=Integer.parseInt(j.substring(2,4)),g=Integer.parseInt(j.substring(4,7));g=g>=900?1000+g:2000+g;return d.getDayOfMonth()==dan&&d.getMonthValue()==m&&d.getYear()==g;}catch(RuntimeException e){return false;}
    }

    public String obrisiOsobuPoId(Integer id) {
        if(id==null)return "Ne postoji osoba sa datim id-em";
        String sql="DELETE FROM Osoba WHERE id=?";
        try(Connection c=connect();PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,id);int broj=p.executeUpdate();ucitajOsobeIzBaze();return broj>0?"Osoba je uspjesno obrisana":"Ne postoji osoba sa datim id-em";}
        catch(SQLException e){return e.getMessage();}
    }
    public String obrisiOsobu(Integer id){return obrisiOsobuPoId(id);}
}
