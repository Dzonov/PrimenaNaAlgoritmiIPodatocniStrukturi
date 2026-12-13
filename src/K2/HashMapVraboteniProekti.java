//package K2;
//import java.util.Scanner;
///*
//Во оваа задача ќе работите со два објекти „Вработени“ и „Проекти“.
//
//Еден вработен е дефиниран со 2 вредности: Име (String), Возраст (цел број).
//
//Еден проект е дефиниран со 2 вредности: Работно Време (цел број), Плата по час (цел број).
//
//За даден проект вкупната плата се пресметува како производ на работното време и платата по час.
//
//Вработените ќе добиваат понудени проекти, и треба да го изберат проектот од кој ќе добијат најголема плата (доколку имаат избор од повеќе проекти со иста најголема плата, тогаш првиот таков).
//
//Ваша задача ќе биде да им помогнете на вработените со тоа што ќе искористите CBHT со 10 кофички каде што за секој вработен ќе ја чувате неговата најдобра понуда.
//
//За хеш функција користете производ од возраста на вработениот и ASCII вредноста на првата буква од името на вработениот.
//
//Влез:
//Во првиот ред е даден еден цел број N кој го означува бројот на понуди. Потоа во следните N редови се дадени по 4 вредности, информациите за понудите, името и возраста на вработениот и работното време и платата од час на проектот соодветно:
//
//
//N
//name_1 age_1 time_1 rate_1
//name_2 age_2 time_2 rate_2
//...
//name_N age_N time_N rate_N
//Излез:
//
//Отпечатете ја целата табела (со готовиот toString метод).
//
//Секој вработен да се печати во формат "<name, age>" каде на местото на name и age треба да стои името и возраста на вработениот соодветно (имплементирајте го ова во toString метод)
//
//Секој проект да се печати во формат "<time, rate>" каде на местото на time и rate треба да стои работното време и платата по час на проектот соодветно (имплементирајте го ова во toString метод)
//
//Пример:
//Влез:
//5
//Martin 25 3 100
//Jana 26 4 90
//Martin 25 5 120
//Jana 26 2 95
//Nenad 20 6 80
//Излез:
//0:<<Nenad, 20>,<6, 80>>
//1:
//2:
//3:
//4:<<Jana, 26>,<4, 90>>
//5:<<Martin, 25>,<5, 120>>
//6:
//7:
//8:
//9:
//
//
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
//
//class Person implements Comparable<Person> {
//    String name;
//    int age;
//
//    Person(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//
//    @Override
//    public String toString() {
//        return "<" + name + ", " + age + ">";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (!(o instanceof Person)) return false;
//        Person other = (Person) o;
//        return name.equals(other.name) && age == other.age;
//    }
//
//    @Override
//    public int hashCode() {
//        return age * name.charAt(0);
//    }
//
//    @Override
//    public int compareTo(Person other) {
//        int c = name.compareTo(other.name);
//        if (c != 0) return c;
//        return Integer.compare(age, other.age);
//    }
//}
//
//class Project {
//    int time;
//    int rate;
//
//    Project(int time, int rate) {
//        this.time = time;
//        this.rate = rate;
//    }
//
//    int totalPay() {
//        return time * rate;
//    }
//
//    @Override
//    public String toString() {
//        return "<" + time + ", " + rate + ">";
//    }
//}
//
//public class HashMapVraboteniProekti {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        CBHT<Person, Project> table = new CBHT<>(10);
//
//        for (int i = 0; i < n; i++) {
//            String name = sc.next();
//            int age = sc.nextInt();
//            int time = sc.nextInt();
//            int rate = sc.nextInt();
//
//            Person person = new Person(name, age);
//            Project project = new Project(time, rate);
//
//            SLLNode<MapEntry<Person, Project>> node = table.search(person);
//            if (node == null) {
//                table.insert(person, project);
//            }
//
//            else if (project.totalPay() > node.element.value.totalPay()) {
//                table.insert(person, project);
//            }
//        }
//
//        System.out.println(table);
//    }
//}