package CF;

import java.util.Arrays;
import java.util.LinkedList;

public class linkedList {
    public static void main(String[] args){
        //LinkedList As List Done
//        LinkedList<Integer> linkedList = new LinkedList<>();
//        linkedList.add(1);
//        linkedList.add(2);
//        linkedList.add(3);
//        linkedList.get(2);//O(n)'
//        linkedList.addLast(4);//0(1)
//        linkedList.addFirst(0);//0(1)
//        linkedList.getFirst();
//        linkedList.getLast();
//        System.out.println(linkedList);
//        linkedList.removeIf(x->x%2==0);
//        System.out.println(linkedList);
//        LinkedList<String> Animals = new LinkedList<>(Arrays.asList("Cat","Dog","Elephant"));
//        LinkedList<String> AnimalsToRemove = new LinkedList<>(Arrays.asList("Dog","Lion"));
//        Animals.remove(AnimalsToRemove);
//        System.out.println(Animals);
        LinkedList<Integer>LL = new LinkedList<>();
        LL.add(1);
        LL.add(2);
        LL.add(3);
        System.out.println(LL);
        LL.get(2);
        LL.addLast(4);
        LL.addFirst(0);
        System.out.println(LL);
        LL.getFirst();
        LL.getLast();
        System.out.println(LL);
        LL.removeIf(x-> x%2==0);
        System.out.println(LL);
        LinkedList<String> Animals = new LinkedList<>(Arrays.asList("Cat","Dog","Horse"));
        LinkedList<String> AnimalsToRemove = new LinkedList<>(Arrays.asList("Lion","Cat"));
        Animals.remove(AnimalsToRemove);
        System.out.println(Animals);

    }
}
