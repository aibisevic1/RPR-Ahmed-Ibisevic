package model;

public class Predmet {
    private Integer id; private String naziv; private Double ects;
    public Predmet() {}
    public Predmet(Integer id,String naziv,Double ects){this.id=id;setNaziv(naziv);setEcts(ects);}
    public Predmet(String naziv,Double ects){this(null,naziv,ects);}
    public Integer getId(){return id;} public void setId(Integer id){this.id=id;}
    public String getNaziv(){return naziv;}
    public void setNaziv(String naziv){if(naziv==null||naziv.trim().length()<5||naziv.trim().length()>100)throw new IllegalArgumentException("Naziv predmeta mora imati izmedju 5 i 100 znakova!");this.naziv=naziv.trim();}
    public Double getEcts(){return ects;}
    public void setEcts(Double ects){if(ects==null||ects<5||ects>20)throw new IllegalArgumentException("ECTS krediti moraju biti izmedju 5.0 i 20.0!");double d=ects-Math.floor(ects);if(Math.abs(d)>0.001&&Math.abs(d-0.5)>0.001)throw new IllegalArgumentException("Prva decimala ECTS kredita mora biti 0 ili 5!");this.ects=ects;}
    @Override public String toString(){return id+", "+naziv+", "+ects;}
}
