package zadatak1;

public class PretragaNit extends Thread {
    private final int pocetak,kraj,trazeni;

    public PretragaNit(int pocetak,int kraj,int trazeni) {
        this.pocetak=pocetak;
        this.kraj=kraj;
        this.trazeni=trazeni;
    }

    @Override
    public void run() {
        for (int i=pocetak;i<kraj;i++) {
            if (Main.brojevi[i]==trazeni) {
                System.out.println("Nit [" + pocetak + "," + kraj + ") pronašla je broj "
                        + trazeni + " na indeksu " + i);
                System.exit(0); // gasi i ostale niti
            }
        }
    }
}
