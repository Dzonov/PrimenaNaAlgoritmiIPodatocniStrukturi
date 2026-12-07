package K2.HesiranjeOd0.Lesni;
import java.util.HashMap;
import java.util.Scanner;
/*
Se vnesuva broj N, a potoa N zapisi vo format:<imeNaIgrac> <poeni>

Eden igrac moze da ima poveke zapisi vo razlicni rundi. Treba da se soberat site poeni
za sekoj igrac i na kraj da se ispecati sekoj igrac so negoviot vkopen zbir na poeni.
*/
public class BrojNaPoeniNaIgrac {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        HashMap<String,Integer> mapa = new HashMap<>();
        for(int i=0;i<n;i++){
            String ime = scanner.next();
            int poeni = scanner.nextInt();
            Integer poenii=mapa.get(ime);
            if(poenii!=null) {
                mapa.put(ime, poenii + poeni);
            }else{
                mapa.put(ime,poeni);
            }
        }
        System.out.println(mapa);
    }
}
