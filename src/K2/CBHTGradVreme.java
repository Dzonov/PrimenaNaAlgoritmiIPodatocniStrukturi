//package K2;
//import java.util.Scanner;
///*
//На влез во оваа задача ќе ви бидат дадени редови како следниот формат:
//Ime Prezime budzhet ip_adresa vreme grad cena
//Пример
//Jovan Todorov 1000 10.73.112.200 15:30 Bitola 760
//Кое што значи дека лицето со Име и Презиме Jovan Todorov, има буџет од 1000 денари, има IP адреса со мрежа 10.73.112 и домаќин (host number) 200, и се приклучил во 15:30 часот за да купи билет кон Bitola кој што чини 760 денари.
//
//Ќе ви бидат дадени N такви редови, по што ќе следи празен ред па уште M редови од истиот формат, кои ќе ги користиме за тестирање.
//
//Од редот за тестирање треба да го извадите градот и потоа да го одговорите следното прашање со овој град:
//
//Од сите N лица на влез, кои купуваат билет за до истиот град
//колку од нив се вклучиле подоцна од 11:59; и
//од овие, кој од нив се вклучил најрано?
//(погледнете го тест примерот!)
//
//(доколку има повеќе со исто најмало време тогаш кој е првиот таков во влезот?) (секогаш ќе постои барем еден таков)
//
//
//
//
//Ова ќе треба да го направите за сите M редови за тестирање!
//
//Препорака, користете OBHT и/или CBHT.
//*/
//class MapEntry<K extends Comparable<K>, E> {
//    // Each MapEntry object is a pair consisting of a key (a Comparable object)
//    // and a value (an arbitrary object).
//    K key;
//    E value;
//
//    public MapEntry(K key, E val) {
//        this.key = key;
//        this.value = val;
//    }
//
//    public String toString() {
//        return "<" + key + "," + value + ">";
//    }
//}
//class SLLNode<E> {
//    protected E element;
//    protected SLLNode<E> succ;
//
//    public SLLNode(E elem, SLLNode<E> succ) {
//        this.element = elem;
//        this.succ = succ;
//    }
//}
//
//
//class CBHT<K extends Comparable<K>, E> {
//
//    // An object of class CBHT is a closed-bucket hash table, containing
//    // entries of class MapEntry.
//    private SLLNode<MapEntry<K, E>>[] buckets;
//
//    @SuppressWarnings("unchecked")
//    public CBHT(int m) {
//        // Construct an empty CBHT with m buckets.
//        buckets = (SLLNode<MapEntry<K, E>>[]) new SLLNode[m];
//    }
//
//    private int hash(K key) {
//        // Translate key to an index of the array buckets.
//        return Math.abs(key.hashCode()) % buckets.length;
//    }
//
//    public SLLNode<MapEntry<K, E>> search(K targetKey) {
//        // Find which if any node of this CBHT contains an entry whose key is equal to targetKey.
//        // Return a link to that node (or null if there is none).
//        int b = hash(targetKey);
//        SLLNode<MapEntry<K, E>> currNode = buckets[b];
//        while (currNode != null) {
//            MapEntry<K, E> currEntry = currNode.element;
//            if (currEntry.key.equals(targetKey)) return currNode;
//            else currNode = currNode.succ;
//        }
//        return null;
//    }
//
//    public void insert(K key, E val) {
//        // Insert the entry <key, val> into this CBHT.
//        // If entry with same key exists, overwrite it.
//        MapEntry<K, E> newEntry = new MapEntry<>(key, val);
//        int b = hash(key);
//        SLLNode<MapEntry<K, E>> currNode = buckets[b];
//        while (currNode != null) {
//            MapEntry<K, E> currEntry = currNode.element;
//            if (currEntry.key.equals(key)) {
//                // Make newEntry replace the existing entry ...
//                currNode.element = newEntry;
//                return;
//            } else currNode = currNode.succ;
//        }
//        // Insert newEntry at the front of the SLL in bucket b ...
//        buckets[b] = new SLLNode<>(newEntry, buckets[b]);
//    }
//
//    public void delete(K key) {
//        // Delete the entry (if any) whose key is equal to key from this CBHT.
//        int b = hash(key);
//        SLLNode<MapEntry<K, E>> predNode = null, currNode = buckets[b];
//        while (currNode != null) {
//            MapEntry<K, E> currEntry = currNode.element;
//            if (currEntry.key.equals(key)) {
//                if (predNode == null) buckets[b] = currNode.succ;
//                else predNode.succ = currNode.succ;
//                return;
//            } else {
//                predNode = currNode;
//                currNode = currNode.succ;
//            }
//        }
//    }
//
//    public String toString() {
//        String temp = "";
//        for (int i = 0; i < buckets.length; i++) {
//            temp += i + ":";
//            SLLNode<MapEntry<K, E>> curr = buckets[i];
//            while (curr != null) {
//                temp += curr.element.toString() + " ";
//                curr = curr.succ;
//            }
//            temp += "\n";
//        }
//        return temp;
//    }
//}
//class Person{
//    String ime;
//    String prezime;
//    int budzet;
//    String ipAdresa;
//    String vreme;
//    String grad;
//    int cena;
//    Person(String ime, String prezime, int budzet, String ipAdresa, String vreme, String grad, int cena){
//        this.ime=ime;
//        this.prezime=prezime;
//        this.budzet=budzet;
//        this.ipAdresa=ipAdresa;
//        this.vreme=vreme;
//        this.grad=grad;
//        this.cena=cena;
//    }
//}
//class CityInfo {
//    int count = 0;
//    Person bestPerson = null;
//}
//public class CBHTGradVreme {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int n = scanner.nextInt();
//        CBHT<String,CityInfo> mapa = new CBHT<>(n*2);
//        for(int i=0;i<n;i++){
//            String ime=scanner.next();
//            String prezime=scanner.next();
//            int budzet=scanner.nextInt();
//            String ipAdresa=scanner.next();
//            String vreme=scanner.next();
//            String grad=scanner.next();
//            int cena=scanner.nextInt();
//            Person person = new Person(ime,prezime,budzet,ipAdresa,vreme,grad,cena);
//            String [] delovi = vreme.split(":");
//            int saatovi = Integer.parseInt(delovi[0]);
//            int minuti = Integer.parseInt(delovi[1]);
//            int vkupnoVoMinuti = saatovi * 60 +minuti;
//            int edinaesetIPedesetIDevet = 11 * 60 + 59;
//            if (vkupnoVoMinuti>edinaesetIPedesetIDevet){
//                SLLNode<MapEntry<String,CityInfo>> node = mapa.search(person.grad);
//                CityInfo info;
//                if(node==null){
//                    info = new CityInfo();
//                    mapa.insert(person.grad,info);
//                }else{
//                    info = node.element.value;
//                }
//                info.count++;
//                if (info.bestPerson == null) {
//                    info.bestPerson = person;
//                }else {
//                    String[] deloviBP = info.bestPerson.vreme.split(":");
//                    int saatoviBP = Integer.parseInt(deloviBP[0]);
//                    int minutiBP = Integer.parseInt(deloviBP[1]);
//                    int vkupnoVoMinutiBP = saatoviBP * 60 + minutiBP;
//                    if (vkupnoVoMinuti < vkupnoVoMinutiBP) {
//                        info.bestPerson = person;
//                    }
//                }
//            }
//        }
//        int m = scanner.nextInt();
//        for(int i=0;i<m;i++) {
//            String ime = scanner.next();
//            String prezime = scanner.next();
//            int budzet = scanner.nextInt();
//            String ipAdresa = scanner.next();
//            String vreme = scanner.next();
//            String grad = scanner.next();
//            int cena = scanner.nextInt();
//            SLLNode<MapEntry<String,CityInfo>> node  =  mapa.search(grad);
//            if(node!=null){
//                CityInfo info = node.element.value;
//                System.out.println("City: "+ grad + " has the following number of customers:");
//                System.out.println(info.count);
//                System.out.println("The user who logged on earliest after noon from that city is:");
//                System.out.println(info.bestPerson.ime + " " + info.bestPerson.prezime + " with salary " + info.bestPerson.budzet + " from address " + info.bestPerson.ipAdresa + " who logged in at " + info.bestPerson.vreme);
//                System.out.println();
//            }
//        }
//    }
//}
