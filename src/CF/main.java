package CF;

import java.util.*;

class Student implements Comparable<Student>{
    private String Name;
    private double Gpa;
    public Student(String Name , double Gpa){
        this.Name = Name;
        this.Gpa = Gpa;
    }
    public String GetName(){
        return Name;
    }
    public double GetGpa() {
        return Gpa;
    }
    @Override
    public int compareTo(Student o){
        return Double.compare(o.GetGpa(), this.GetGpa());
    }
    @Override
    public String toString() {
        return "Student{" +
                "Name='" + Name + '\'' +
                ", Gpa=" + Gpa +
                '}';
    }
}
//Ascending
class StringLengthComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2){
        return s1.length() - s2.length();
    }
}
//Descending
class MyComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1;
    }
    //4.compareTo(3) --> 4,3

}
    public class main {
        public static void main(String[] args) {
            //List<String> words = Arrays.asList("Banana","Apple","Date");
            //words.sort(new StringLengthComparator());
            //words.sort((a,b)->a.length()-b.length());
            //System.out.println(words);
            //List<Integer> list = new ArrayList<>();
            //list.add(1);
            //list.add(3);
            //list.add(2);
            //list.sort(new MyComparator());
            //list.sort((a,b)->b-a);
            //System.out.println(list);


            //Student
            List<Student> students = new ArrayList<>();
        students.add(new Student("Alice",3.5));
        students.add(new Student("Ali",4.5));
        students.add(new Student("ce",5.6));
        students.add(new Student("Ae",6.5));
        Comparator<Student> comparator = Comparator.comparing(Student::GetGpa).reversed().thenComparing(Student::GetName);
        students.sort((a,b)->{
            if(b.GetGpa() - a.GetGpa() > 0){
                return 1;
            }else if(b.GetGpa() - a.GetGpa()<0) {
            return -1;
            }else{
                return a.GetName().compareTo(b.GetName());
            }
      });
            students.sort(comparator);//you can pass it with this also paste in asc order
        for(Student s : students){
            System.out.println(s.GetName()+ " " +s.GetGpa());
        }
        }
    }



