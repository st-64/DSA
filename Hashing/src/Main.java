/*
#HASHING
  -Using Hashing technique process to make 2 data structures:
    -Map
        -HashMap
        -linkedHashMap
        -TreeMap

    -Set
        -HashSet
        -linkedHashSet
        -TreeSet
*/

import java.util.*;

public class Main {
//    static class HashMap<K,V> { //Generics
//        private class Node {
//            K key;
//            V value;
//
//            public Node(K key, V value) {
//                this.key = key;
//                this.value = value;
//            }
//        }
//
//        private int n; //n
//        private int N;
//        private LinkedList<Node> [] buckets; //N = buckets.length
//
//        @SuppressWarnings("unchecked")
//        public HashMap(){
//            this.N = 4;
//            this.buckets = new LinkedList[4];
//            for (int i = 0; i < 4; i++) {
//                this.buckets[i] = new LinkedList<>();
//            }
//        }
//
//        private int hashFunction(K key) {
//            int hc = key.hashCode();
//            //12133213, -123242
//            return Math.abs(hc)% N;
//        }
//
//        private int SearchInLL(K key, int bi) {
//            LinkedList<Node> ll = buckets[bi];
//            int di = 0;
//            for (int i = 0; i < ll.size(); i++) {
//                Node node = ll.get(i);
//                if (node.key == key) {
//                    return di;
//                }
//                di++;
//            }
//
//            return -1;
//        }
//
//        @SuppressWarnings("unchecked")
//        private void rehash() {
//            LinkedList<Node> []oldBuck = buckets;
//            buckets = new LinkedList[N*2];
//            N = 2*N;
//            for (int i = 0; i < buckets.length; i++) {
//                buckets[i] = new LinkedList<>();
//            }
//
//            //nodes -> ad in bucket
//            for (LinkedList<Node> ll : oldBuck) {
//                for (int j = 0; j < ll.size(); j++) {
//                    Node node = ll.get(j);
//                    put(node.key, node.value);
//                }
//            }
//        }
//
//        public void put(K key, V value) { //O(lambda) -> O(1)
//            int bi = hashFunction(key); //0 to n-1
//            int di = SearchInLL(key, bi); //valid; -1
//
//            if (di != -1) {
//                Node node = buckets[bi].get(di);
//                node.value = value;
//            } else {
//                buckets[bi].add(new Node(key, value));
//                n++;
//            }
//
//            double lambda = (double)n/N;
//            if (lambda > 2.0) {
//                rehash();
//            }
//        }
//
//        public boolean containsKey(K key) {  //O(1)
//            int bi = hashFunction(key); //0 to n-1
//            int di = SearchInLL(key, bi); //valid; -1
//
//            if (di != -1) {
//                return true;
//            } else {
//                return false;
//            }
//        }
//
//        public V remove(K key) { //O(1)
//            int bi = hashFunction(key); //0 to n-1
//            int di = SearchInLL(key, bi); //valid; -1
//
//            if (di != -1) {
//                Node node = buckets[bi].remove(di);
//                n--;
//                return node.value;
//            } else {
//                return null;
//            }
//        }
//
//        public V get(K key) { //O(1)
//            int bi = hashFunction(key); //0 to n-1
//            int di = SearchInLL(key, bi); //valid; -1
//
//            if (di != -1) {
//                Node node = buckets[bi].get(di);
//                return node.value;
//            } else {
//                return null;
//            }
//        }
//
//        public ArrayList<K> keySet() {
//            ArrayList<K> keys = new ArrayList<>();
//
//            for (int i = 0; i < buckets.length; i++) {
//                LinkedList<Node> ll = buckets[i];
//                for (Node node: ll) {
//                    keys.add(node.key);
//                }
//            }
//            return keys;
//        }
//
//        public boolean isEmpty() {
//            return n == 0;
//        }
//    }

    /*
        Valid Anagram
        Given two strings s and t, return true
        if t is an anagram of s, and false other
        -wise. An Anagram is a word or phrase
        formed by rearranging the letters of a
        different word or phrase, typically using
        all the original letters exactly once.

        s = "race" t = "care" TRUE
        s = "heart" t = "earth" TRUE
        s = "tulip" t = "lipid" FALSE
    */
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (map.get(ch) != null)
                if (map.get(ch) == 1)
                    map.remove(ch);
                else
                    map.put(ch, map.get(ch)-1);
            else
                return false;
        }
        return map.isEmpty();
    }

    /*
        Find Itinerary from Tickets
            "Chennai" -> "Bengaluru"
            "Mumbai" -> "Delhi"
            "Goa" -> "Chennai"
            "Delhi" -> "Goa"

            "Mumbai" -> "Delhi" -> "Goa" -> "Chennai" -> "Bengaluru"
    */
    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String,String> reMap = new HashMap<>();

        for (String key: tickets.keySet())
            reMap.put(tickets.get(key), key);

        for (String key : tickets.keySet())
            if (!reMap.containsKey(key))
                return key; //Starting Point

        return null;
    }


    public static void main(String[] args) {
        /*
        HashMap :
            -it stores pairs type data
            -(key, value)
        */

        //Create
//        HashMap<String, Integer> hm = new HashMap<>();

        //insert - O(1)
//        hm.put("India", 100);
//        hm.put("China", 150);
//        hm.put("US", 100);
//        hm.put("Indonesia", 100);
//
//        System.out.println(hm);
//
//        //Get - O(1)
//        int population = hm.get("India");
//        System.out.println(population);
//
//        System.out.println(hm.get("Pakistan")); //"null" because it is not exist in a mp
//
//        //ContainsKey - O(1)
//        System.out.println(hm.containsKey("India")); //true
//        System.out.println(hm.containsKey("Pakistan")); //false
//
//        //Remove - O(1)
//        System.out.println(hm.remove("China"));
//        System.out.println(hm.remove("Pakistan")); //"not delete" because it is not exist in a mp
//        System.out.println(hm);
//
//        //size
//        System.out.println(hm.size());
//
//        //IsEmpty
//        hm.clear();
//        System.out.println(hm.isEmpty());


        //Iteration on HashMap
        //hm.entrySet()
//        Set<String> keys = hm.keySet();
//        System.out.println(keys);
//
//        for (String k: keys){
//            System.out.println("key=" + k + ", value=" + hm.get(k));
//        }
//
//        System.out.println(hm.entrySet());

        /*
        Implementation HashMap
        put(), get(), containsKey(), remove(), size() --> O(1)
        */

//        HashMap<String, Integer> hm = new HashMap<>();
//        hm.put("India", 100);
//        hm.put("China", 150);
//        hm.put("US", 50);
//        hm.put("A", 5);
//        hm.put("B", 100);
//        hm.put("C", 150);
//        hm.put("D", 50);
//        hm.put("E", 50);
//        hm.put("Pakistan", 5);
//
//        ArrayList<String> keys = hm.keySet();
//        for (String key : keys) {
//            System.out.println(key + ", " + hm.get(key) + ", " + hm.containsKey(key));
//            System.out.println(hm.remove(key));
//        }
//
//        if (hm.isEmpty())
//            System.out.println("HashMap is Empty");
//        else
//            System.out.println("HashMap is not Empty");

        /*
        LinkedHashMap
            -Keys are insertion ordered
        */

//        HashMap<String, Integer> hm = new HashMap<>();
//        hm.put("India", 100);
//        hm.put("China", 150);
//        hm.put("US", 50);
//        hm.put("A", 5);
//        hm.put("B", 100);
//        hm.put("C", 150);
//        hm.put("D", 50);
//        hm.put("E", 50);
//        hm.put("Pakistan", 5);

//        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
//        lhm.put("India", 100);
//        lhm.put("China", 150);
//        lhm.put("US", 50);
//        lhm.put("A", 5);
//        lhm.put("B", 100);
//        lhm.put("C", 150);
//        lhm.put("D", 50);
//        lhm.put("E", 50);
//        lhm.put("Pakistan", 5);

        /*
        Tree Map
            -keys are sorted
            put, get, remove are O(logn)
            -it is internally implemented using
            Red Black Tree -> BST(Self-Balancing-Tree)
        */

//        TreeMap<String, Integer> tm = new TreeMap<>();
//        tm.put("India", 100);
//        tm.put("China", 150);
//        tm.put("US", 50);
//        tm.put("A", 5);
//        tm.put("B", 100);
//        tm.put("C", 150);
//        tm.put("D", 50);
//        tm.put("E", 50);
//        tm.put("Pakistan", 5);
//
//        System.out.println("HM: \n" + hm);
//        System.out.println("LHM: \n" + lhm);
//        System.out.println("TM: \n" + tm);


        /*
        Majority Element
            -Given an integer array of size n,
            find all elements that appear more
            than [n/3] times.

            nums[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};
            //1

            nums[] = {1, 2};
            //1, 2
        */
//        int [] arr = {1, 3, 2, 5, 1, 3, 1, 5, 1};
//        HashMap<Integer, Integer> map = new HashMap<>();
//
//        for (int i : arr) {
//            if (map.containsKey(i)) {
//                map.put(i, map.get(i) + 1);
//            } else
//                map.put(i, 1);
//            map.put(i, map.getOrDefault(i, 0) + 1);
//        }
//
//        Set<Integer> keySet = map.keySet();
//        for (Integer key: map.keySet()) {
//            if (map.get(key) > arr.length/3)
//                System.out.print(key + " ");
//        }

        //Valid Anagram
//        String s = "race";
//        String t = "care";
//        System.out.println(isAnagram(s, t));

        /*
        HashSet
            -no duplicates
            -unordered
            -NULL is allowed

            add, contains, remove was constant
         */

//        HashSet<Integer> set = new HashSet<>();
//        set.add(1);
//        set.add(2);
//        set.add(4);
//        set.add(2);
//        set.add(1);
//
//        System.out.println(set);
//        set.remove(2);
//        if (set.contains(2)) {
//            System.out.println("Set contains 2");
//        }
//        System.out.println(set);
//        System.out.println(set.size());
//        set.clear();
//        System.out.println(set.size());
//        System.out.println(set.isEmpty());

        /*
        Iteration on HashSet
            a.using Iterators
            b.using Enhanced for loop
        */
//        HashSet<String> cities = new HashSet<>();
//        cities.add("Delhi");
//        cities.add("Kodala");
//        cities.add("Bengaluru");
//        cities.add("Noida");
//        cities.add("Mumbai");
//        System.out.println("HS: \n" +cities);
        //a
//        Iterator it = cities.iterator();
//        while (it.hasNext())
//            System.out.println(it.next());

        //b
//        for (String city: cities)
//            System.out.println(city);

        /*
        Linked HashSet
            -Ordered using DLL
        */
//        LinkedHashSet<String> lhs = new LinkedHashSet<>();
//        lhs.add("Delhi");
//        lhs.add("Kodala");
//        lhs.add("Bengaluru");
//        lhs.add("Noida");
//        lhs.add("Mumbai");
//        System.out.println("LHS: \n" +lhs);

        /*
        TreeSet -> treemap(RedBlackTree)
            -Sorted in ascending order
            -NULL values are NOT allowed
        */
//        TreeSet<String> ts = new TreeSet<>();
//        ts.add("Delhi");
//        ts.add("Kodala");
//        ts.add("Bengaluru");
//        ts.add("Noida");
//        ts.add("Mumbai");
//        System.out.println("TS: \n" +ts);

        /*
        Count Distinct Elements
        num = {4, 3, 2, 5, 6, 7, 3, 4, 2,1}
        ans = 7
        */

//        int [] num = {4, 3, 2, 5, 6, 7, 3, 4, 2, 1};
//        HashSet<Integer> s = new HashSet<>();
//
//        for (int i : num)
//            s.add(i);
//
//        System.out.println(s);

        /*
        Union & Intersection
            arr1 = {7, 3, 9}
            arr2 = {6, 3, 9, 2, 9, 4}

            union = 6(7,3,9,6,2,4)
            intersection = 2(3,9)
        */
//        int [] arr1 = {7, 3, 9};
//        int [] arr2 = {6, 3, 9, 2, 9, 4};
//        HashSet<Integer> set = new HashSet<>();
//
//        //union
//        for (int i : arr1)
//            set.add(i);
//
//        for (int i : arr2)
//            set.add(i);
//
//        System.out.println("Union = " + set.size() + set);

        //Intersection
//        set.clear();
//        for (int i : arr1)
//            set.add(i);
//
//        int count = 0;
//        ArrayList<Integer> intersec = new ArrayList<>();
//        for (int i : arr2)
//            if (set.contains(i)){
//                intersec.add(i);
//                count++;
//                set.remove(i);
//            }
//
//        System.out.println("Intersection = " + count + intersec);

        /*
        Find Itinerary from Tickets
            "Chennai" -> "Bengaluru"
            "Mumbai" -> "Delhi"
            "Goa" -> "Chennai"
            "Delhi" -> "Goa"

            "Mumbai" -> "Delhi" -> "Goa" -> "Chennai" -> "Bengaluru"
        */

//        HashMap<String, String> tickets = new HashMap<>();
//        tickets.put("Chennai", "Bengaluru");
//        tickets.put("Mumbai", "Delhi");
//        tickets.put("Goa", "Chennai");
//        tickets.put("Delhi", "Goa");
//
//        String start = getStart(tickets);
//        System.out.print(start);
//        for (String key : tickets.keySet()) {
//            System.out.print(" -> " + tickets.get(start));
//            start = tickets.get(start);
//        }

        /*
        Largest Subarrayw ith 0 sum:  O(n)
            arr = {15, -2, 2, -8, 1, 7, 10, 23}
            ans = 5

            arr = {3, 4, 5}
            ans = 0
        */
//        int [] arr = {15, -2, 2, -8, 1, 7, 10, 23};
//        int [] arr = {3, 4, 5};
//        HashMap<Integer, Integer> map = new HashMap<>();
//        //(sum, idx)
//
//        int sum = 0;
//        int len = 0;
//
//        for (int j = 0; j < arr.length; j++) {
//            sum += arr[j];
//            if (map.containsKey(sum))
//                len = Math.max(len, j-map.get(sum));
//            else
//                map.put(sum, j);
//        }
//
//        System.out.println("Largest subarray with sum as 0 => " + len);

        /*
        Subarray Sum equal to K
            arr = {1, 2, 3} K = 3   return number of each subarrays
            ans = 2 (1,2)(3)
        */
        int [] arr = {10, 2, -2, -20, 10};
        int K = -10;

        HashMap<Integer, Integer> map = new HashMap<>();
        //(sum, count)
        map.put(0, 1);

        int sum = 0;
        int ans = 0;

        for (int j = 0; j < arr.length; j++) { //O(n)
            sum += arr[j]; //sum(j)
            if (map.containsKey(sum-K))
                ans += map.get(sum-K);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println(ans);
    }
}