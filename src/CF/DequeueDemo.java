package CF;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeueDemo {
    public static void main(String[] args){
        Deque<Integer> deque1 = new ArrayDeque<>();
        //No Need To Shift Element , just shift head and tail
        deque1.addFirst(10);
        deque1.addFirst(20);
        deque1.addFirst(5);
        deque1.addFirst(25);
        System.out.println(deque1);
        System.out.println("First Element: " + deque1.getFirst());
        System.out.println("Last Element: " + deque1.getLast());
        deque1.removeFirst();//remove 5;
        deque1.pollLast();//remove last 25
        for(int num:deque1){
            System.out.println(num);
        }
        //double ended queue
        //allows insertion and deletion of elemts from both ends
        //versatile than regular queues and stack because they support all operations of both
        /*Deque<Integer> deque1 = new ArrayDeque<>();//Faster Iteration , Low Memory, no null allowed
        // Circular , Head And Tail
        // No Need To Shift Element , Just shift head and tail
        deque1.addFirst(10);
        deque1.addLast(20);
        deque1.offerFirst(5);
        deque1.offerLast(25);
        // 5,10,20,25
        System.out.println(deque1);
        System.out.println("First Element: " + deque1.getFirst()); // Output 5
        System.out.println("Last Element: " + deque1.getLast()); // Output 25
        deque1.removeFirst(); // Remove 5
        deque1.pollLast(); // Remove 25
        //Current Deque 10 20
        for(int num : deque1){
            System.out.println(num);
        }
        Deque<Integer> deque2 = new LinkedList<>();//Insertion , Deletion Somewhere in Middle
       */

    }
}
