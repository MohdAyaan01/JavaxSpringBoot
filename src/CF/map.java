package CF;

import java.util.*;

//map is an object that maps keys to values. it cannot contains duplicate keys and each keys can mao to at most one value.
//Hashmap
public class map {
    public static void main(String[] args){
     HashMap<Integer,String> hashMap = new HashMap<>();
     hashMap.put(1,"Ayaan");
     hashMap.put(2,"Mohd");
     hashMap.put(3,"Siddiqui");
     System.out.println(hashMap);
     String Student = hashMap.get(3);
     System.out.println(Student);
     String s = hashMap.get(69);
     System.out.println(s);
        System.out.println(hashMap.containsKey(2));
        System.out.println(hashMap.containsValue("Siddiqui"));
        Set<Integer> Integer = hashMap.keySet();
        for(int i:Integer){
            System.out.println(hashMap.get(i));
        }
        Set<Map.Entry<Integer,String>> entries = hashMap.entrySet();
        for(Map.Entry<Integer,String>entry:entries){
            System.out.println(entry.getKey() + " " + entry.getValue());
            System.out.println(entry.getValue().toUpperCase());
        }
        System.out.println(hashMap);
        hashMap.remove(2);
        System.out.println(hashMap);
        boolean res = hashMap.remove(1,"Siddiqui");
        System.out.println("REMOVED ? :" + res);
        System.out.println(hashMap);
    }
}
/*
public class map {
    public static void main(String[] args){
        HashMap<Integer, String> hashMap = new HashMap<>(17,0.5f);
        hashMap.put(1,"Ayaan");
        hashMap.put(2,"Mohd");
        hashMap.put(3,"Siddiqui");
        System.out.println(hashMap);
        String Student = hashMap.get(3);
        System.out.println(Student);
        String s = hashMap.get(69);
        System.out.println(s);
        System.out.println(hashMap.containsKey(2));
        System.out.println(hashMap.containsValue("Siddiqui"));
        Set<Integer> integers = hashMap.keySet();
        for(int i : integers){
            System.out.println(hashMap.get(i));
        }
        Set<Map.Entry<Integer,String>> entries = hashMap.entrySet();
        for(Map.Entry<Integer, String> entry : entries){
            System.out.println(entry.getKey()+ " " + entry.getValue());
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(hashMap);
        //hashMap.remove(2);
        boolean res = hashMap.remove(1,"Nitin");
        System.out.println("REMOVED ? :" + res);
        System.out.println(hashMap);

        List<Integer> list = Arrays.asList(2,4,32,43,4,432);
        list.contains(32);
    }
}*/
// Internal Structure Of HashMap
// 4 Basic Components-> Key, value, bucket, hashFunction
// hash function is an algo that takes an input(or "key") and returns a fixed size string of bytes, typically a numerical value

