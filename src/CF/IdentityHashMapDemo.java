package CF;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
/*
public class IdentityHashMapDemo {
    public static void main(String[] args){
        String Key1 = new String("key");
        String Key2 = new String("key");
        System.out.println(System.identityHashCode(Key1));//is a number based on the objects identity the number differs
        // for example 12322213334 and 1200493002
        System.out.println(System.identityHashCode(Key2));
        //hashCode() for a string is based on its text, the same number 106079
        System.out.println(Key1.hashCode());
        System.out.println(Key2.hashCode());
        Map<String , Integer> map = new IdentityHashMap<>();
        //hashcode and equals
        //identity hashmap runs on object
        //this map checks key1 == key2 , which is false , so they are two different keys
        map.put(Key1,1); // key, 1
        map.put(Key2,2); // key, 2
        //System.out.println(Key1.equals(Key2));//true it will replaced key value
        //equals method
        System.out.println(map);
    }
}*/

public class IdentityHashMapDemo {
    public static void main(String[] args){
        String Key1 = new String("key");
        String Key2 = new String("key");
        System.out.println(System.identityHashCode(Key1));
        System.out.println(System.identityHashCode(Key2));
        System.out.println(Key1.hashCode());
        System.out.println(Key2.hashCode());
        Map<String,Integer> map = new IdentityHashMap<>();
        map.put(Key1,1);
        map.put(Key2,2);
        System.out.println(Key1.equals(Key2)); //true it will replaced key values
        //Equals Method
        System.out.println(map);
    }
}
