package CF;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueDemo {
    public static void main(String[] args){
        //LinkedList<Integer> list = new LinkedList<>();
//        list.addFirst(3);
//        list.addFirst(2);
//        list.addFirst(69);
//        list.removeFirst();
//        list.addLast(1);//enqueue
//        list.addLast(2);//enqueue
//        list.addLast(3);//enqueue
//        System.out.println(list);
//        Integer i = list.removeFirst();//dequeue
//        System.out.println(list);
//        list.getFirst();//Peek
//
//        Queue<Integer> list = new LinkedList<>();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        System.out.println(list);
//        Integer i = list.remove();
//        System.out.println(list);

        Queue<Integer> Queue = new LinkedList<>();
        Queue.add(1);
        System.out.println(Queue.size());

        System.out.println(Queue.remove()); //throws exception if empty
        System.out.println(Queue.poll());

        //System.out.println(Queue.element()); //throws exception if empty
        System.out.println(Queue.peek());

        Queue<Integer> Queue2 = new ArrayBlockingQueue<>(2);
        System.out.println(Queue2.add(1));
        System.out.println(Queue2.offer(2));
        System.out.println(Queue2.add(3));//throws exception, false


    }
}
