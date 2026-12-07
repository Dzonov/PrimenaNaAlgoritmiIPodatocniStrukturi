package K2.HesiranjeOd0.Najlesni;
import java.util.HashMap;
import java.util.Scanner;
/*
Imenik
Ocenki na ucenici: Se vnesuvaat N parovi (ime, ocena) i potoa se bara ocena za dadeno ime.
Ako ne postoi, se pecati deka ne e pronajden.
*/
public class OcenaNaUcenik {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        HashMap<String,Integer> mapa = new HashMap<>();
        for(int i=0;i<n;i++){
            String ime= scanner.next();
            Integer ocena = scanner.nextInt();
            mapa.put(ime,ocena);
//            mapa.put(scanner.next(),scanner.nextInt());
        }
        System.out.println(mapa);
        String imeStoSeBara= scanner.next();
        Integer postoi= mapa.get(imeStoSeBara);
        if(postoi!=null){
            System.out.println(postoi);
        }else{
            System.out.println("Ne e pronajden");
        }
        scanner.close();
    }
}
