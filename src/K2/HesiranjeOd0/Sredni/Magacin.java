package K2.HesiranjeOd0.Sredni;
import java.util.HashMap;
import java.util.Scanner;

/*
Se vnesuva broj N, a potoa N komandi vo eden od ovie formati:

DODADI <proizvod> <kolicina> — ja zgolemuva zalihata za <kolicina> (ako proizvodot ne postoi vo mapata, pocnuva od 0).

PRODAJ <proizvod> <kolicina> — ja namaluva zalihata samo ako ima dovolno (segasnaZaliha >= kolicina) i pecati "Prodadeno".
 Ako proizvodot ne postoi ili nema dovolno zaliha, ne ja menuva zalihata i pecati "Nema dovolno zaliha".

PROVERI <proizvod> — ja pecati segasnata zaliha za <proizvod>, ili "Nema proizvod" ako ne postoi vo mapata.

Na kraj od programata, ispecati ja celata mapa (System.out.println(magacin);) i brojot na razlicni proizvodi (magacin.size())
*/
public class Magacin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        HashMap<String, Integer> mapa = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String korisnik = scanner.next();
            int promena = scanner.nextInt();
            int segasno = mapa.getOrDefault(korisnik, 0);
            if (promena >= 0) {
                mapa.put(korisnik, segasno + promena);
            } else {
                int trosok = -promena;
                if (segasno >= trosok) {
                    mapa.put(korisnik, segasno - trosok);
                    System.out.println("Prodadeno");
                } else {
                    System.out.println("Nema dovolno zaliha");
                }
            }
        }
        System.out.println(mapa);
        System.out.println(mapa.size());
        scanner.close();
    }
}
