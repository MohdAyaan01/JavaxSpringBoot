package CF;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashCodeAndEqualsMethod {
    public static void main(String[] args) {
        HashMap<Person, String> map = new HashMap<>();
        Person p1 = new Person("Alice", 1);
        Person p2 = new Person("Bob", 2);
        Person p3 = new Person("Alice", 1);

        map.put(p1, "Engineer");//hashCode1 --> Index1
        map.put(p2, "Designer");//hashCode2 --> Index2
        map.put(p3, "Manager");//hashCode1 --> Index1 --> equals() --> replace
        //Both p1 and p2 hashcode different and stored in diff index
        System.out.println("HashMap Size" + map.size());
        System.out.println("Value of p1" + map.get(p1));
        System.out.println("Value of p3" + map.get(p3));

//        System.out.println(p1);

//
//        Map<String,Integer> map1 = new HashMap<>();
//        map1.put("Shubham",90);//hashcode1 --> index1
//        map1.put("Neha",92);//hashcode2 --> index2
//        map1.put("Shubham",99);// hashcode1 --> index1 --> equals() --> replace
    }
}
class Person {
    private String name;
    private int id;

    public Person(String name, Integer id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public Integer getId(){
        return id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,id);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == null){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(getClass() !=  obj.getClass()){
            return false;
        }
        Person other = (Person) obj;
        return id == other.getId() && Objects.equals(name, other.getName());
    }

    @Override
    public String toString() {
        return "id:" + id + " name" + name;
    }
}