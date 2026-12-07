package K2.HesiranjeOd0.Lesni;
import java.util.HashMap;
import java.util.Scanner;
/*
Se vnesuva broj N, a potoa N zborovi. Treba da se izbroi kolku pati se pojavuva sekoj zbor i na
kraj da se ispecatat site zborovi i nivniot broj na pojavuvanja.
*/
public class BrojNaPojavuvanjeNaZborovi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String,Integer> mapa = new HashMap<>();
        int n = scanner.nextInt();
        for(int i=0;i<n;i++){
            String ime = scanner.next();
            int segasno = mapa.getOrDefault(ime, 0);
            mapa.put(ime, segasno + 1);
        }
        System.out.println(mapa);
    }
}
