package zadatak1;

import java.util.Random;

public class Main {
    public static final int VELICINA=100_000_000;
    public static final int BROJ_NITI=16;

    // int[] umjesto List<Integer> radi manje potrošnje memorije
    public static int[] brojevi;

    public static void main(String[] args) {
        Random random=new Random();
        brojevi=new int[VELICINA];
        for (int i=0;i<VELICINA;i++) {
            brojevi[i]=random.nextInt(1_000_000_000);
        }

        // uzet sa nasumične pozicije, pa sigurno postoji u kolekciji
        int trazeni=brojevi[random.nextInt(VELICINA)];
        System.out.println("Tražimo broj " + trazeni);

        for (int i=0;i<BROJ_NITI;i++) {
            // long zbog prekoračenja pri množenju
            int pocetak=(int)((long)i*VELICINA/BROJ_NITI);
            int kraj=(int)((long)(i+1)*VELICINA/BROJ_NITI);
            new PretragaNit(pocetak,kraj,trazeni).start();
        }
    }
}
