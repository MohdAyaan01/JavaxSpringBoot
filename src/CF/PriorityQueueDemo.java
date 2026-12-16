package CF;

import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args){
        // Part of the queue interface
        // orders element based on their natural ordering (for primitives lowest first)
        // custom comparator for customised ordering
        //does not allow null element
        //PriorityQueue<Integer> pq = new PriorityQueue<>();
        //pq.add(15);
        //pq.add(10);
        //pq.add(30);
        //pq.add(5);
        //System.out.println(pq);//not sorted
        // while(!pq.isEmpty()){
          //  System.out.println(pq.poll());
        //}// internal working
        // Priority Queue is implemented as a min-heap by default (for natural ordering)
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(15);
        pq.add(10);
        pq.add(30);
        pq.add(5);
        System.out.println(pq);//not sorted
        while (!pq.isEmpty()){
            System.out.println(pq.poll());
        }
    }
}
