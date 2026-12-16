package CF;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
/*
public class EnumMapDemo {
    public static void main(String[] args){
        // array of size same as enum
        // no hashing
        // ordinal/index is used
        //Faster than hashmap
        //memory efficient
        Map<Day,String> map = new EnumMap<>(Day.class);
        map.put(Day.TUESDAY, "GYM");
        map.put(Day.MONDAY, "WALK");
        System.out.println((Day.MONDAY.ordinal()));
    }
}
enum Day{
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
*/

public class EnumMapDemo {
    public static void main(String[] args){
        Map<Day,String> map = new EnumMap<>(Day.class);
        map.put(Day.TUESDAY,"Gym");
        map.put(Day.FRIDAY,"Walk");
        System.out.println(Day.MONDAY.ordinal());
    }
}
enum Day{
    MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY
}