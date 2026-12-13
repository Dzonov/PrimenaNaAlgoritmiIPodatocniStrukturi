//package K2;
//
//import java.util.Scanner;
///*
//Дадени се повеќе GPGPU кластери, секој со одреден број графички процесори (GPUs). Секој кластер има единствено име,
//а секој GPU има идентификатор што е единствен во рамките на неговиот кластер. За секој GPU се добиваат мерења на
// тековно зафатената VRAM меморија. Потоа е даден каталог со вкупниот VRAM капацитет на секој GPU во секој кластер.
//  Сите количини на меморија се цели броеви изразени во GB.
//
//Потребно е да се зачува последното мерење за секој GPU и да се одговорат M барања од системскиот администратор. Ако
// барањето содржи само име на кластер, да се испечати вкупната слободна VRAM меморија на сите GPUs во тој кластер, во
//  обликот cluster totalFreeVram. Ако барањето содржи име на кластер и идентификатор на GPU, да се испечати слободната
//  VRAM меморија само за тој GPU, во обликот cluster gpu freeVram. Секој одговор се печати во нов ред, според редоследот на барањата.
//
//Сите кластери и GPUs наведени во мерењата и барањата постојат во каталогот. За секој GPU од каталогот има барем едно
//мерење, а неговата зафатена меморија е во интервалот [0, вкупен капацитет]. Во каталогот секој GPU во одреден кластер се
// појавува точно еднаш.
//
//Последно мерење: Мерењата пристигнуваат по ред и можат да се однесуваат на ист GPU во ист кластер повеќе пати. Новото
// мерење ја заменува претходната вредност за тој GPU во тој кластер. Зафатената меморија не се собира низ мерењата.
//  Каталогот и барањата се задаваат по сите мерења.
//
//Слободна меморија: Слободната VRAM меморија на еден GPU е разликата меѓу неговиот капацитет од каталогот и зафатената
//меморија од последното мерење. Вкупната слободна меморија на кластер е збирот на слободната меморија на сите негови GPUs.
//
//Влез: Во првиот ред е даден бројот N на мерења. Во следните N редови е дадено по едно мерење од обликот cluster gpu
// occupiedVram. Потоа е даден бројот K на записи во каталогот, по кој следуваат K редови од обликот cluster gpu capacity.
// На крај е даден бројот M на барања, по кој следуваат M редови, секој со cluster или cluster gpu. Броевите N, K и M се позитивни.
// Имињата на кластерите и идентификаторите на GPUs не содржат празни места.
//
//Излез: За секое барање да се испечати по еден ред. За барање за цел кластер, редот е од обликот cluster totalFreeVram.
//За барање за конкретен GPU, редот е од обликот cluster gpu freeVram.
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
//
//class OBHT<K extends Comparable<K>, E> {
//
//    // An object of class OBHT is an open-bucket hash table, containing entries
//    // of class MapEntry.
//    private MapEntry<K, E>[] buckets;
//
//    // buckets[b] is null if bucket b has never been occupied.
//    // buckets[b] is former if bucket b is formerly-occupied
//    // by an entry that has since been deleted (and not yet replaced).
//
//    static final int NONE = -1; // ... distinct from any bucket index.
//
//    @SuppressWarnings({"rawtypes", "unchecked"})
//    private static final MapEntry former = new MapEntry(null, null);
//    // This guarantees that, for any genuine entry e,
//    // e.key.equals(former.key) returns false.
//
//    private int occupancy = 0;
//    // ... number of occupied or formerly-occupied buckets in this OBHT.
//
//    @SuppressWarnings("unchecked")
//    public OBHT(int m) {
//        // Construct an empty OBHT with m buckets.
//        buckets = (MapEntry<K, E>[]) new MapEntry[m];
//    }
//
//
//    private int hash(K key) {
//        // Translate key to an index of the array buckets.
//        return Math.abs(key.hashCode()) % buckets.length;
//    }
//
//
//    public int search(K targetKey) {
//        // Find which if any bucket of this OBHT is occupied by an entry whose key
//        // is equal to targetKey. Return the index of that bucket.
//        int b = hash(targetKey);
//
//        for (int n_search = 0; n_search < buckets.length; n_search++) {
//            MapEntry<K, E> currEntry = buckets[b];
//            if (currEntry == null) return NONE;
//            else if (currEntry.key.equals(targetKey)) return b;
//            else b = (b + 1) % buckets.length;
//        }
//        return NONE;
//    }
//
//    public MapEntry<K, E> getBucket(int bucket) {
//        return buckets[bucket];
//    }
//
//
//    public void insert(K key, E val) {
//        // Insert the entry <key, val> into this OBHT.
//        MapEntry<K, E> newEntry = new MapEntry<K, E>(key, val);
//        int b = hash(key);
//        int n_search = 0;
//        Integer free_position = null;
//        Integer existing_position = null;
//        while (n_search < buckets.length) {
//            MapEntry<K, E> currEntry = buckets[b];
//            if (currEntry == null) {
//                if (free_position == null) free_position = b;
//                break;
//            } else if (key.equals(currEntry.key)) {
//                existing_position = b;
//                break;
//            } else {
//                if (currEntry == former && free_position == null) {
//                    free_position = b;
//                }
//                b = (b + 1) % buckets.length;
//                n_search++;
//            }
//        }
//        if (existing_position != null)
//            buckets[existing_position] = newEntry;
//        else if (free_position != null) {
//            buckets[free_position] = newEntry;
//            if (++occupancy == buckets.length) {
//                System.out.println("Hash tabelata e polna!!!");
//            }
//        } else {
//            // failed to insert, table was already full
//        }
//    }
//
//
//    @SuppressWarnings("unchecked")
//    public void delete(K key) {
//        // Delete the entry (if any) whose key is equal to key from this OBHT.
//        int b = hash(key);
//        int n_search = 0;
//        while (n_search < buckets.length) {
//            MapEntry<K, E> currEntry = buckets[b];
//            if (currEntry == null) return;
//            else if (currEntry.key.equals(key)) {
//                buckets[b] = former;
//                return;
//            } else {
//                b = (b + 1) % buckets.length;
//                n_search++;
//            }
//        }
//    }
//
//
//    public String toString() {
//        String temp = "";
//        for (int i = 0; i < buckets.length; i++) {
//            temp += i + ":";
//            if (buckets[i] == null)
//                temp += "\n";
//            else if (buckets[i] == former)
//                temp += "former\n";
//            else
//                temp += buckets[i] + "\n";
//        }
//        return temp;
//    }
//
//
//    public OBHT<K, E> clone() {
//        OBHT<K, E> copy = new OBHT<K, E>(buckets.length);
//        for (int i = 0; i < buckets.length; i++) {
//            MapEntry<K, E> e = buckets[i];
//            if (e != null && e != former)
//                copy.buckets[i] = new MapEntry<K, E>(e.key, e.value);
//            else
//                copy.buckets[i] = e;
//        }
//        return copy;
//    }
//}
//
//public class OBHTgpu {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        if (!scanner.hasNextInt()) {
//            scanner.close();
//            return;
//        }
//
//        int n = scanner.nextInt();
//        int capMeasurements = Math.max(101, n * 2 + 1);
//        OBHT<String, OBHT<String, Long>> latestOccupied = new OBHT<>(capMeasurements);
//
//        for (int i = 0; i < n; i++) {
//            String cluster = scanner.next();
//            String gpu = scanner.next();
//            long occupiedVram = scanner.nextLong();
//
//            int clusterIdx = latestOccupied.search(cluster);
//            OBHT<String, Long> gpuTable;
//            if (clusterIdx == OBHT.NONE) {
//                gpuTable = new OBHT<>(capMeasurements);
//                latestOccupied.insert(cluster, gpuTable);
//            } else {
//                gpuTable = latestOccupied.getBucket(clusterIdx).value;
//            }
//            gpuTable.insert(gpu, occupiedVram);
//        }
//
//        int k = scanner.nextInt();
//        int capCatalog = Math.max(101, k * 2 + 1);
//        OBHT<String, OBHT<String, Long>> gpuFreeVram = new OBHT<>(capCatalog);
//        OBHT<String, Long> clusterTotalFreeVram = new OBHT<>(capCatalog);
//
//        for (int i = 0; i < k; i++) {
//            String cluster = scanner.next();
//            String gpu = scanner.next();
//            long capacity = scanner.nextLong();
//
//            int cIdx = latestOccupied.search(cluster);
//            OBHT<String, Long> occGpus = latestOccupied.getBucket(cIdx).value;
//            int gIdx = occGpus.search(gpu);
//            long occupied = occGpus.getBucket(gIdx).value;
//
//            long freeVram = capacity - occupied;
//
//            int freeClusterIdx = gpuFreeVram.search(cluster);
//            OBHT<String, Long> freeGpuTable;
//            if (freeClusterIdx == OBHT.NONE) {
//                freeGpuTable = new OBHT<>(capCatalog);
//                gpuFreeVram.insert(cluster, freeGpuTable);
//            } else {
//                freeGpuTable = gpuFreeVram.getBucket(freeClusterIdx).value;
//            }
//            freeGpuTable.insert(gpu, freeVram);
//
//            int totalIdx = clusterTotalFreeVram.search(cluster);
//            long prevTotal = (totalIdx == OBHT.NONE) ? 0L : clusterTotalFreeVram.getBucket(totalIdx).value;
//            clusterTotalFreeVram.insert(cluster, prevTotal + freeVram);
//        }
//
//        int m = scanner.nextInt();
//        scanner.nextLine();
//
//        StringBuilder out = new StringBuilder();
//        for (int i = 0; i < m; i++) {
//            String line = scanner.nextLine().trim();
//            while (line.isEmpty() && scanner.hasNextLine()) {
//                line = scanner.nextLine().trim();
//            }
//            String[] parts = line.split("\\s+");
//            String cluster = parts[0];
//
//            if (parts.length == 2) {
//                String gpu = parts[1];
//                int cIdx = gpuFreeVram.search(cluster);
//                OBHT<String, Long> freeGpuTable = gpuFreeVram.getBucket(cIdx).value;
//                int gIdx = freeGpuTable.search(gpu);
//                long freeVram = freeGpuTable.getBucket(gIdx).value;
//                out.append(cluster).append(" ").append(gpu).append(" ").append(freeVram).append("\n");
//            } else {
//                int tIdx = clusterTotalFreeVram.search(cluster);
//                long totalFree = clusterTotalFreeVram.getBucket(tIdx).value;
//                out.append(cluster).append(" ").append(totalFree).append("\n");
//            }
//        }
//
//        System.out.print(out.toString());
//        scanner.close();
//    }
//}