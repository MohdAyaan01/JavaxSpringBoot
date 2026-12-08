package CF;
import java.util.LinkedHashMap;
import java.util.Map;
/*
public class LRUcache <K,V> extends LinkedHashMap<K,V>{
    private int capacity;

    public LRUcache(int capacity){
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
    public static void main(String[] args){
        LRUcache<String,Integer> studentMap = new LRUcache<>(3);
        studentMap.put("A",90);
        studentMap.put("B",91);
        studentMap.put("C",92);
        studentMap.put("D",93);
        System.out.println(studentMap);
    }
}*/

public class LRUcache<K,V> extends  LinkedHashMap<K,V>{
    private int capacity;
    public LRUcache(int capacity){
        super(capacity,0.75f,true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
    public static void main(String [] args){
        LRUcache<String,Integer> stuMap = new LRUcache<>(3);
        stuMap.put("Mohd Ayaan",91);
        stuMap.put("John Doe",93);
        stuMap.put("Marc Joe",94);
        stuMap.get("Mohd Ayaan");//a is the most recent -> order b,c,a
        stuMap.put("Vini",96);// b is now the oldest -> removed
        System.out.println(stuMap);
    }
}