package CF;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueDemo {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(3);//3
        list.addFirst(2);//2,3
        list.addFirst(69);//69,2,3
        list.removeFirst();//removes -> 69 [2,3]
        list.addLast(1);//enqueue [2,3,1]
        list.addLast(2);//2,3,1,2
        list.addLast(3);//2,3,1,2,3
        System.out.println(list);
        Integer i = list.removeFirst();
        System.out.println(i);
        list.getFirst();//peek
        System.out.println(list);
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        System.out.println(queue.size());
        System.out.println(queue.poll());
        System.out.println(queue.peek());
        System.out.println(queue);
        Integer ii = queue.remove();
        System.out.println(ii);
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
/*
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

 */
        Queue<Integer> queue2 = new ArrayBlockingQueue<>(2);
        System.out.println(queue2.add(1));
        System.out.println(queue2.offer(2));
        System.out.println(queue2.add(3));//Throws An Exception cause array is full

    }
}
