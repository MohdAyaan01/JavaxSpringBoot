package CF;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
/*
public class CopyOnWriteArraySetDemo {
    public static void main(String[] args){
        //Thread-Safe
        //Copy On Write Mechanism
        //No Duplicate Elem
        // Iterators Do Not Reflect Modifications

        System.out.println("\nIterating and modifying ConCurrentSkipList");
        CopyOnWriteArraySet<Integer> copyOnWriteSet = new CopyOnWriteArraySet();
        ConcurrentSkipListSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();
        for(Integer num : copyOnWriteSet){
            System.out.println("Reading From CopyOnWriteArraySet: " + num);
            //Attempting to modify the set during iteration
            copyOnWriteSet.add(6);
        }
        System.out.println("\nIterating and modifying ConCurrentSkipList");
        for(Integer num : concurrentSkipListSet){
            System.out.println("Reading From ConcurrentSkipListSet: " + num);
            //Attempting to modify the set during iteration
            if(num == 5) {
                concurrentSkipListSet.add(6);
            }
        }
    }
}*/
public class CopyOnWriteArraySetDemo {
    public static void main(String[] args){
        CopyOnWriteArraySet<Integer> set = new CopyOnWriteArraySet<>();
        set.add(1);
        set.add(2);
        set.add(2);//Ignored Duplicate
        System.out.println(set);//[1,2]
        for(Integer n:set){
            set.add(99);//Safe , No Exception
        }
        System.out.println(set);//1,2,99
    }
}