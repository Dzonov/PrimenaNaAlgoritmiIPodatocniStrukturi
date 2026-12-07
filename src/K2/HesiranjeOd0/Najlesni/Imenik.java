package K2.HesiranjeOd0.Najlesni;
import java.util.HashMap;
import java.util.Scanner;
/*
Zadaca 1B (Lesna — Telefonen imenik)
Se vnesuva broj N, a potoa N zapisi vo format:
DODADI <ime> <broj> — go dodava imeto i telefonskiot broj vo mapata (ako imeto veke postoi, go azurira brojot).
BARAJ <ime> — go pecati brojot za toa ime, ili "Nema broj" ako ne postoi.
IZBRISI <ime> — go brise imeto ako postoi i pecati "Izbrisano", a ako ne postoi pecati "Ne postoi".
Na kraj od programata, ispecati ja celata mapa i kolku zapisi ima (size()).
*/
public class Imenik {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        HashMap<String,Integer> imenik = new HashMap<>();
        for(int i=0;i<n;i++){
            String ime= scanner.next();
            Integer broj = scanner.nextInt();
            imenik.put(ime,broj);
        }
        System.out.println("Dolzina na mapata pred brisenje:" + imenik.size());
        System.out.println(imenik);
        String ime = scanner.next();
        Integer nekojBroj = imenik.get(ime);
        if(nekojBroj!=null){
            System.out.println(nekojBroj);
        }else{
            System.out.println("Nema broj");
        }
        if(nekojBroj!=null){
            imenik.remove(ime);
            System.out.println("Izbrisano");
        }else{
            System.out.println("Ne postoi");
        }
        System.out.println("Dolzina na mapata posle brisenje:" + imenik.size());
        System.out.println(imenik);
        scanner.close();
    }
}
