package CF;

import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
/*
public class SetOverview {
    public static void main(String[] args){
        //Set is A collection that cannot contain duplicate elements
        //Faster Operations
        //Map --> hashMap, LinkedHashMap, TreeMap, EnumMap
        //Set --> HashSet, LinkedHashSet, TreeSet, EnumSet, These Methods are not thread safe
        NavigableSet<Integer> set = new TreeSet<>();//UnOrder If You Want Oder Use LinkedHashSet, if sorted manner use treeset
        set.add(12);
        set.add(11);
        set.add(14);
        System.out.println(set);
        System.out.println(set.contains(12));
        System.out.println(set.remove(14));
        set.clear();
        System.out.println(set.isEmpty());
        for(int i:set){
            System.out.println(i);
        }
        //For ThreadSafe
        Set<Integer> set1 = new ConcurrentSkipListSet<>();
        //UnModifible
        Set<Integer> integers = Set.of(1,2,3,4,5,6,7,8,9,10,11);//allow more than 10
        Collections.unmodifiableSet(integers);
    }
}*/

public class SetOverview {
    public static void main(String[] args){
        NavigableSet<Integer> set = new TreeSet<>();
        set.add(12);
        set.add(11);
        set.add(14);
        System.out.println(set);
        System.out.println(set.contains(12));
        System.out.println(set.remove(14));
        set.clear();
        System.out.println(set.isEmpty());
        for(int i:set){
            System.out.println(i);
        }
        //For Thread-Safe
        Set<Integer> integers = Set.of(1,2,3,4,5,6,7,8,9,10,11);
        Collections.unmodifiableSet(integers);
        System.out.println(integers);
    }
}