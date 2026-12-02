package CF;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args){
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        System.out.println(stack);
        Integer RemoveEle = stack.pop();
        System.out.println(stack);
        Integer peek = stack.peek();
        System.out.println(peek);
        System.out.println(stack);
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());
        int Search = stack.search(1);
        System.out.println(Search);
//        Stack<Integer> stack = new Stack<>();
//        stack.push(1);
//        stack.push(2);
//        System.out.println(stack);
//        Integer removeELe = stack.pop();
//        System.out.println(stack);
//        Integer peek = stack.peek();
//        System.out.println(peek);
//        System.out.println(stack);
//        System.out.println(stack.isEmpty());
//        System.out.println(stack.size());
//        int search = stack.search(1);
//        System.out.println(search);

//        //LinkedList As Stack
//        LinkedList<Integer> ll = new LinkedList<>();
//        ll.addLast(1);
//        ll.addLast(2);
//        ll.addLast(3);
//        ll.getLast();
//        ll.removeLast();
//        ll.isEmpty();
        ArrayList<Integer>arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.get(arr.size()-1);
        arr.remove(arr.size()-1);
//        //ArrayList As Stack
//        ArrayList<Integer> arr = new ArrayList<>();
//        arr.add(1);
//        arr.add(2);
//        arr.add(3);
//        arr.get(arr.size()-1);//peek
//        arr.remove(arr.size()-1);//pop

    }
}
