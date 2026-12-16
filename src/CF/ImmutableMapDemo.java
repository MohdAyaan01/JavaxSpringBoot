package CF;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/*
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
}*/
public class ImmutableMapDemo {
    public static void main(String[] args){
        Map<String,Integer> map = Map.of("A",1,"B",2,"C",3);
        map.put("D",4);//UnsupportedOperatorException
        map.remove("A");//UnSupportedOperatorException
        System.out.println(map.get("A"));//1(Reading Is Fine)
    }
}
//Rules Of Map.of
//No Null keys or values (it throws NullPointerException)
//No Duplicate keys(it throws Illegal Argument Exception)
//The Iteration Order is not guaranteed and can differ between runs