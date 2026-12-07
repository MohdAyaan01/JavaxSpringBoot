package CF;
import java.util.LinkedHashMap;
import java.util.Map;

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
}
