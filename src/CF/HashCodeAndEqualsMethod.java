package CF;

import java.util.HashMap;
import java.util.Objects;
//
//public class HashCodeAndEqualsMethod {
//    public static void main(String[] args) {
//        HashMap<Person, String> map = new HashMap<>();
//        Person p1 = new Person("Alice", 1);
//        Person p2 = new Person("Bob", 2);
//        Person p3 = new Person("Alice", 1);
//
//        map.put(p1, "Engineer");//hashCode1 --> Index1
//        map.put(p2, "Designer");//hashCode2 --> Index2
//        map.put(p3, "Manager");//hashCode1 --> Index1 --> equals() --> replace
//        //Both p1 and p2 hashcode different and stored in diff index
//        System.out.println("HashMap Size" + map.size());
//        System.out.println("Value of p1" + map.get(p1));
//        System.out.println("Value of p3" + map.get(p3));
//
////        System.out.println(p1);
//
////
////        Map<String,Integer> map1 = new HashMap<>();
////        map1.put("Shubham",90);//hashcode1 --> index1
////        map1.put("Neha",92);//hashcode2 --> index2
////        map1.put("Shubham",99);// hashcode1 --> index1 --> equals() --> replace
//    }
//}
    public class HashCodeAndEqualsMethod {
        public static void main(String[] args){
            HashMap<Person,String> map = new HashMap<>();
            Person P1 = new Person("Mohd",1);
            Person P2 = new Person("Ayaan",2);
            Person P3 = new Person("Siddiqui",1);
            map.put(P1,"Engineer");//HashCode1 -> Index1
            map.put(P2,"Designer");//HashCode2 -> Index2
            map.put(P3,"Manager");//HashCode1->Index1->Equals()->Replace
            System.out.println("HashMap Size" + map.size());
            System.out.println("Value of p1" + map.get(P1));
            System.out.println("Value of p3" + map.get(P3));
            System.out.println(P1);
            //For Each put java call the hashcode() on the key, finds the drawer, and checks equals() against keys already there
            //if key is equal the value gets replaced
            //otherwise a new added
        }
}
class Person{
    private String Name;
    private Integer Id;
    Person(String name, Integer id){
        this.Name = name;
        this.Id = id;
    }
    public String getName(){
        return Name;
    }
    public Integer getId(){
        return Id;
    }

    @Override
    public int hashCode() {//it combines both fields into one int. two people with the same name and id always give the same number
        return Objects.hash(Name,Id);
    }

    @Override
    public boolean equals(Object obj) {//it return true only if the other pbject is a person with same Id and name
        if(this == obj){//Nothing To Compare
            return true;
        }
        if(obj == null){//Must Also Be A Person
            return false;
        }
        if(getClass() != obj.getClass()){//Cast To Access Fields
            return false;
        }
        Person other = (Person) obj;
        return Id == other.getId() && Objects.equals(Name, other.getName());
    }

    @Override
    public String toString() {//println(P1) calls the automatically. without it you'd see something like Person!1b6d3586
        return "Id :" + Id + "Name :" + Name;
    }
}
