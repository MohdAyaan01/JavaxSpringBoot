package CF;

import java.util.*;

public class SortedMapDemo {
    public static void main(String[] args){
        SortedMap<Integer,String> sortedMap = new TreeMap<>();
        sortedMap.put(91,"Ayaan");
        sortedMap.put(98,"Joe");
        sortedMap.put(92,"Doe");
        sortedMap.put(95,"Moe");
        sortedMap.get(91);
        sortedMap.containsKey(92);
        sortedMap.containsValue(95);
//        System.out.println(sortedMap);
//        System.out.println(sortedMap.firstKey());
//        System.out.println(sortedMap.lastKey());
//        System.out.println(sortedMap.headMap(91));
//        System.out.println(sortedMap.headMap(91));
//        System.out.println(sortedMap);
        NavigableMap<Integer,String> navigableMap = new TreeMap<>();
        navigableMap.put(1,"Moe");
        navigableMap.put(2,"Joe");
        navigableMap.put(3,"Doe");
        navigableMap.put(4,"Koe");
        System.out.println();
        System.out.println(navigableMap);
        System.out.println(navigableMap.lowerKey(4));
        System.out.println(navigableMap.ceilingKey(4));
        System.out.println(navigableMap.higherEntry(1));;
        System.out.println(navigableMap.descendingMap());
    }
}
/*
public class SortedMapDemo {
    public static void main(String[] args) {
        SortedMap<Integer,String> sortedMap = new TreeMap<>((a,b)->b-a);
        sortedMap.put(91,"Mohd");
        sortedMap.put(99,"Ayaan");
        sortedMap.put(78,"Siddiqui");
        sortedMap.put(77,"Abc");
        sortedMap.get(77);
        sortedMap.containsKey(78);
        sortedMap.containsValue(77);
//        System.out.println(sortedMap);
//        System.out.println(sortedMap.firstKey());
//        System.out.println(sortedMap.lastKey());
//        System.out.println(sortedMap.headMap(91));//exclude
//        System.out.println(sortedMap.headMap(91));//include
//        sortedMap.subMap(78,91);

        NavigableMap<Integer,String> navigableMap = new TreeMap<>();
        navigableMap.put(1,"ONE");
        navigableMap.put(3,"THREE");
        navigableMap.put(2,"TWO");
        System.out.println(navigableMap);
        System.out.println(navigableMap.lowerKey(4));
        System.out.println(navigableMap.ceilingKey(4));
        System.out.println(navigableMap.higherEntry(1));
        System.out.println(navigableMap.descendingMap());
    }
}*/