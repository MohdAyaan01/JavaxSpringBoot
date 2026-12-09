package CF;

import java.util.ArrayList;
import java.util.List;

public abstract class ComparableDemo {
    public static void main(String[] args){
        List<Student> list = new ArrayList<>();
        list.add(new Student("A",4.9));
        list.add(new Student("B",5.9));
        list.add(new Student("C",6.9));
        list.add(new Student("D",7.9));
        list.sort(null);
        System.out.println(list);

    }

    public abstract int compareTo(Student o);
}
