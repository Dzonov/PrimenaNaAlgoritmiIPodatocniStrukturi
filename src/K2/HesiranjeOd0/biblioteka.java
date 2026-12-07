package K2.HesiranjeOd0;
import java.util.HashMap;
import java.util.Scanner;

import java.util.Map;
import java.util.Set;
import java.util.Collection;
/*
1. Dodavanje i menuvanje elementi
put(K key, V value) — dodava nov par kluc ->  vrednost,ili ja prepisuva vrednosta ako klucot veke postoi. Ja vraka starata vrednost (ili null ako nemalo).
putIfAbsent(K key, V value) — dodava samo ako klucot seuste ne postoi (ili mu e null vrednosta).
putAll(Map<? extends K, ? extends V> m) — gi kopira site parovi od druga mapa vo tekovnata.
replace(K key, V value) — ja menuva vrednosta samo ako klucot veke postoi.
replace(K key, V oldValue, V newValue) — ja menuva vrednosta samo ako tekovnata vrednost e ednakva na oldValue.

2. Citanje i proverka
get(Object key) — ja vraka vrednosta za dadeniot kluc, ili null ako ne postoi.
getOrDefault(Object key, V defaultValue) — ja vraka vrednosta za klucot, a ako ne postoi vraka defaultValue namesto null.
containsKey(Object key) — vraka true ako postoi takov kluc.
containsValue(Object value) — vraka true ako barem eden kluc ja ima taa vrednost.
size() — go vraka brojot na parovi (kluc -> vrednost) vo mapata.
isEmpty() — vraka true ako mapata nema nitu eden element.

3. Brisenje elementi
remove(Object key) — go brise klucot i negovata vrednost, i ja vraka izbrisanata vrednost (ili null).
remove(Object key, Object value) — go brise samo ako klucot se sovpaga so dadeniot value (true/false).
clear() — gi brise site elementi od mapata.

4. Pogledi i iteriranje
keySet() — vraka Set<K> so site klucevi.
values() — vraka Collection<V> so site vrednosti.
entrySet() — vraka Set> so site parovi (getKey(), getValue()).

5. Napredni metodi za presmetki
computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) — ako klucot ne postoi, presmetuva nova vrednost preku funkcijata, ja stava vo mapata i ja vraka. Korisno e na primer za lista kako vrednost (HashMap<String, List<Integer>>).
computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) — ja presmetuva novata vrednost samo ako klucot veke postoi.
compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) — sekogas presmetuva nova vrednost za klucot (moze i da go izbrise ako vrati null).
merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) — odlicno za broenje (na primer mapa.merge(zbor, 1, Integer::sum)).
*/
public class biblioteka {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String,Integer> mapa = new HashMap<>();
        mapa.put("Blagoj",90);  // vmetnuvame vo mapata
        mapa.put("Damjana",91);
        mapa.putIfAbsent("Blagojce",90); // vmetnuvame ako ne postoi takov
        mapa.putIfAbsent("Blagojce",90); // ova ne se put bidejki ima veke takov
        System.out.println(mapa);
        HashMap<String,Integer> mapaZaPutAll = new HashMap<>();
        mapaZaPutAll.putAll(mapa); // se sto ima vo mapa se stava vo mapaZaPutALL
        System.out.println(mapaZaPutAll);
        mapa.replace("Damjana",100); // ako ima kluc so ime Damjana se menuva vrednosta na 100
        mapa.replace("Blagojco",100); // ova ne se replace bidejki nema takov
        System.out.println(mapa);
        mapa.replace("Damjana",100,150); // ako vrednosta na key damjana e ista so old value, se stava nova vrednost new value
        System.out.println(mapa);
        mapa.replace("Damjana",101,200); // ovde ne se menuva nisto bidejki 101 ne e isto so poslednata vrednost na toj key, potocno Damjana
        System.out.println(mapa);
        Integer imaKluc = mapa.get("Damjana"); // vraka vrednost na Damjana ako postoi
        Integer nemaKluc = mapa.get("Damjanaaaaaaa"); // dobivame null bidejki nemame damjanaaaaaaa vo mapata
        System.out.println(imaKluc);
        System.out.println(nemaKluc);
        Integer imaKlucc = mapa.getOrDefault("Damjana",100); // vraka vrednost na Damjana, ako ja nema, vraka defalut value
        Integer nemaKlucc = mapa.getOrDefault("Damjanaaaaaaaaaaa",100); // dobivame 100 bidejki ja nemame damjanaaaaa vo mapata
        System.out.println(imaKlucc);
        System.out.println(nemaKlucc);
        System.out.println(mapa.containsKey("Blagoj")); // vraka true bidejki Blagoj postoi
        System.out.println(mapa.containsKey("Blagojjjjj")); // vraka false bidejki ne postoi kluc Blagojjjjj
        System.out.println(mapa.containsValue(90)); // vraka true bidejki postoi kluc so vrednost 90
        System.out.println(mapa.containsValue(999999)); // vraka false bidejki 99999 nema ni eden kluc
        System.out.println(mapa.size()); // vraka dolzina
        System.out.println(mapa.isEmpty()); // ako ima nesto vo nea = false, ako nema = true; // ovaa e polna ke bide false
        HashMap<String, Integer> proverkaDaliEPrazna = new HashMap<>();
        System.out.println(proverkaDaliEPrazna.isEmpty()); // prazna e, ke bide true
        Integer izbrisanaVrednost= mapa.remove("Blagoj"); // go brise klucot i vrednosta ako klucot e Blagoj
        System.out.println(mapa);
        System.out.println(izbrisanaVrednost);
        Integer izbrisanaVrednostt= mapa.remove("Blagojjjjjjjjjjjjjjj"); // ne go brise bidejki ne postoi kluc so vrednost Blagojjjjjj i ke zacuva null
        System.out.println(mapa);
        System.out.println(izbrisanaVrednostt);
        boolean izbrisanaVrednostSamoAkoKlucotIVrednostaSeIstiSoOvieStoSePrakaat = mapa.remove("Damjana",150); // ako ima kluc Damjana i toj kluc da ima vrednost 150, se brise i vraka true ili false
        System.out.println(mapa);
        System.out.println(izbrisanaVrednostSamoAkoKlucotIVrednostaSeIstiSoOvieStoSePrakaat);
        boolean izbrisanaVrednostSamoAkoKlucotIVrednostaSeIstiSoOvieStoSePrakaat1 = mapa.remove("Blagojcee",90); // kluc Blagojcee nema i zatoa ne se brise bez razlika sto ima kluc so vrednost 90
        System.out.println(mapa);
        System.out.println(izbrisanaVrednostSamoAkoKlucotIVrednostaSeIstiSoOvieStoSePrakaat1);
        mapa.clear(); // gi brise site elementi od mapata
        System.out.println(mapa);
        System.out.println(mapaZaPutAll.keySet()); // vraka set so klucevi
        System.out.println(mapaZaPutAll.values()); // vraka set so vrednosti
        Collection<String> klucevi = mapaZaPutAll.keySet(); // site klucevi gi zacuvuva vo klucevi
        Collection<Integer> vrednosti = mapaZaPutAll.values(); // site vrednosti gi zacuvuva vo vrednosti
        System.out.println(klucevi);
        System.out.println(vrednosti);
        mapaZaPutAll.put("Damjanaaaaaa",9);
        System.out.println(mapaZaPutAll);
        System.out.println(mapaZaPutAll.entrySet()); // dobivame set od site so [] vakvi zagradi
    }
}