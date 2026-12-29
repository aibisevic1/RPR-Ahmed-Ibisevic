package zadatak2;

public class SortiranjeNit extends Thread {
    @Override
    public void run() {
        boolean bilaZamjena;
        do {
            bilaZamjena=false;
            // svaka nit prolazi kroz cijelu kolekciju
            for (int i=0;i<Main.VELICINA-1;i++) {
                // prvo manji indeks, pa nema deadlocka
                zakljucaj(i);
                zakljucaj(i+1);

                int lijevi=Main.brojevi.get(i);
                int desni=Main.brojevi.get(i+1);
                if (lijevi>desni) {
                    Main.brojevi.set(i,desni);
                    Main.brojevi.set(i+1,lijevi);
                    bilaZamjena=true;
                }

                Main.zauzet[i+1].set(false);
                Main.zauzet[i].set(false);
            }
        } while (bilaZamjena);
    }

    private void zakljucaj(int i) {
        while (!Main.zauzet[i].compareAndSet(false,true)) {
            Thread.yield();
        }
    }
}
