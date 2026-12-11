package CF;

import java.util.concurrent.ConcurrentHashMap;

public class ConCurrentHashMapDemo {
    public static void main(String[] args){
        ConcurrentHashMap<Integer,String> conCurrentHashMapDemo = new ConcurrentHashMap<>();
        //Java 7 --> Segment Based Locking --> 16 Segments --> Smaller HashMaps
        //Only The Segment Being Written to or read from is locked
        //read: do not required locking unless there is a write operation happening on the same segment
        //write: lock

        //java 8 --> no segmentation
        // --> Compare And Swap --> no locking except resizing or collision
        //Thread1 A last saw --> x= 42
        //Thread A Work --> z to 50
        //if x is still 42, then change it to 50 else don't change and retry
        //put --> index

        //MAP --> Sorted  --> Thread Safe ---> ConcurrentSkipListMap
    }
}
