package CF;

import java.util.Hashtable;
public class HashTableDemo {
    public static void main(String[] args){
        Hashtable<Integer,String> hashtable = new Hashtable<>();
        hashtable.put(1,"A");
        hashtable.put(2,"B");
        hashtable.put(3,"C");
        System.out.println(hashtable);
        System.out.println("Value Of Key 2: " + hashtable.get(2));
        System.out.println("Does 3 Exits: " + hashtable.containsKey(3));
        hashtable.remove(1);
        System.out.println("After Removing 1:" + hashtable);
        Hashtable<Integer,String> map = new Hashtable<>();
        Thread Thread1 = new Thread(()->{
            for(int i=0; i<1000; i++){
                map.put(i,"Thread 1");
            }
        });
        Thread Thread2 = new Thread(()->{
            for(int i=1000; i<2000; i++){
                map.put(i,"Thread 2");
            }
        });
        Thread1.start();
        Thread2.start();
        try{
            Thread1.join();;
            Thread2.join();
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Final Size Of Map" + map.size());
    }
}
/*
public class HashTableDemo {
    public static void main(String[] args){
        Hashtable<Integer,String> hashtable = new Hashtable<>();
        //hashtable is synchronized
        //no null key or value
        //legacy class , concurrentHashmap
        //slower than map
        //only linked list in case of collision
        //all methods are synchronized
        hashtable.put(1,"A");
        hashtable.put(2,"B");
        hashtable.put(3,"C");
        System.out.println(hashtable);
        System.out.println("Value of Key 2: " + hashtable.get(2));
        System.out.println("Does Key 3 Exists? " + hashtable.containsKey(3));
        hashtable.remove(1);
        System.out.println("After Removing Key 1: " + hashtable);
        Hashtable<Integer, String> map = new Hashtable<>();
        Thread Thread1 = new Thread(()->{
           for(int i=0; i<1000; i++){
               map.put(i,"Thread1");
           }
        });
        Thread Thread2 = new Thread(()->{
            for(int i=1000; i<2000; i++){
                map.put(i,"Thread2");
            }
        });
        Thread1.start();
        Thread2.start();
        try{
            Thread1.join();
            Thread2.join();
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Final Size Of HashMap: " + map.size());
    }
}


 */