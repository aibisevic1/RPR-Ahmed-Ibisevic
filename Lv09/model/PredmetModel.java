package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class PredmetModel {
    private static final PredmetModel INSTANCE=new PredmetModel();
    private final ObservableList<Predmet> predmeti=FXCollections.observableArrayList();
    private PredmetModel(){Database.kreirajTabeleAkoNePostoje();ucitajPredmeteIzBaze();}
    public static PredmetModel getInstance(){return INSTANCE;}
    public ObservableList<Predmet> dajSvePredmete(){ucitajPredmeteIzBaze();return predmeti;}
    public void ucitajPredmeteIzBaze(){predmeti.clear();try(Connection c=Database.connect();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT id,naziv,ects FROM Predmet ORDER BY id")){while(r.next())predmeti.add(new Predmet(r.getInt("id"),r.getString("naziv"),r.getDouble("ects")));}catch(SQLException e){throw new IllegalStateException("SQL greska: "+e.getMessage(),e);}}
    public Predmet dajPredmetPoId(Integer id){if(id==null)return null;try(Connection c=Database.connect();PreparedStatement p=c.prepareStatement("SELECT id,naziv,ects FROM Predmet WHERE id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?new Predmet(r.getInt("id"),r.getString("naziv"),r.getDouble("ects")):null;}}catch(SQLException e){throw new IllegalStateException("SQL greska: "+e.getMessage(),e);}}
    public String dodajPredmet(String naziv,Double ects){try{Predmet p=new Predmet(naziv,ects);try(Connection c=Database.connect();PreparedStatement s=c.prepareStatement("INSERT INTO Predmet(naziv,ects) VALUES(?,?)")){s.setString(1,p.getNaziv());s.setDouble(2,p.getEcts());s.executeUpdate();}ucitajPredmeteIzBaze();return "Predmet je uspjesno dodan!";}catch(IllegalArgumentException|SQLException e){return e.getMessage();}}
    public String azurirajPredmet(Integer id,String noviNaziv,Double noviEcts){if(id==null||dajPredmetPoId(id)==null)return "Ne postoji predmet sa datim id-em";try{Predmet stari=dajPredmetPoId(id);String naziv=noviNaziv==null?stari.getNaziv():noviNaziv;Double ects=noviEcts==null?stari.getEcts():noviEcts;Predmet provjera=new Predmet(id,naziv,ects);try(Connection c=Database.connect();PreparedStatement p=c.prepareStatement("UPDATE Predmet SET naziv=?, ects=? WHERE id=?")){p.setString(1,provjera.getNaziv());p.setDouble(2,provjera.getEcts());p.setInt(3,id);p.executeUpdate();}ucitajPredmeteIzBaze();return "Predmet je uspjesno azuriran!";}catch(IllegalArgumentException|SQLException e){return e.getMessage();}}
    public String obrisiPredmetPoId(Integer id){if(id==null)return "Ne postoji predmet sa datim id-em";try(Connection c=Database.connect();PreparedStatement p=c.prepareStatement("DELETE FROM Predmet WHERE id=?")){p.setInt(1,id);int n=p.executeUpdate();ucitajPredmeteIzBaze();return n>0?"Predmet je uspjesno obrisan":"Ne postoji predmet sa datim id-em";}catch(SQLException e){return e.getMessage();}}
}
