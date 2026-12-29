package zadatak2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

public class Main {
    public static final int VELICINA=5000;
    public static final int BROJ_NITI=50;

    public static AtomicIntegerArray brojevi=new AtomicIntegerArray(VELICINA);
    // po jedna atomska brava za svaki element
    public static AtomicBoolean[] zauzet=new AtomicBoolean[VELICINA];

    public static void main(String[] args) {
        Random random=new Random();
        long sumaPrije=0;
        for (int i=0;i<VELICINA;i++) {
            int broj=random.nextInt(10_000);
            brojevi.set(i,broj);
            zauzet[i]=new AtomicBoolean(false);
            sumaPrije+=broj;
        }

        List<SortiranjeNit> niti=new ArrayList<>();
        for (int i=0;i<BROJ_NITI;i++) {
            niti.add(new SortiranjeNit());
            niti.get(i).start();
        }

        try {
            for (SortiranjeNit nit : niti) {
                nit.join();
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println(brojevi);

        // provjera da je sortirano i da se nijedna vrijednost nije izgubila
        boolean sortiran=true;
        long sumaPoslije=0;
        for (int i=0;i<VELICINA;i++) {
            sumaPoslije+=brojevi.get(i);
            if (i>0 && brojevi.get(i-1)>brojevi.get(i)) sortiran=false;
        }
        System.out.println("Sortiran: " + sortiran);
        System.out.println("Suma ista: " + (sumaPrije==sumaPoslije));
    }
}
