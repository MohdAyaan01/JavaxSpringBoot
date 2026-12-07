package CF;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args){
        LinkedHashMap<String , Integer> linkedHashMap = new LinkedHashMap<>(11,0.3f,true);//Double Linked List it store all the entries
        linkedHashMap.put("Orange",10);
        linkedHashMap.put("Mango",20);
        linkedHashMap.put("Guava",30);
        linkedHashMap.get("Mango");
        linkedHashMap.get("Guava");
        linkedHashMap.get("Mango");
        for(Map.Entry<String,Integer> entry:linkedHashMap.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        HashMap<String,Integer> hashMap = new HashMap<>();
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(hashMap);
        hashMap.put("Ayaan",99);
        hashMap.put("Bob",98);
        hashMap.put("jdj",97);
        Integer res = hashMap.getOrDefault("Ayaan",0);
        hashMap.putIfAbsent("Ayaan",92);
        System.out.println(res);
    }
}
//Caching