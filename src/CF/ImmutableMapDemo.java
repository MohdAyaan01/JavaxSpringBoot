package CF;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    public static void main(String[] args){
        Map<String,Integer> map = new HashMap<>();
        map.put("A",1);
        map.put("B",2);
        Map<String,Integer> map1 = Collections.unmodifiableMap(map);
        System.out.println(map1);
        //map1.put("C",3); throws exceptions
        Map<String,Integer> map2 = Map.of("Ayaan",97,"Mohd",69,"Siddiqui",92);
        map2.put("Joe",88);
        Map<String,Integer> map3 = Map.ofEntries(Map.entry("Ayaan",98),Map.entry("Mohd",97));

    }
}
