package CF;

import java.awt.*;
import java.util.Comparator;
import java.util.concurrent.*;

class Producer implements Runnable{
    private BlockingQueue<Integer> queue;
    private int value = 0;
    public Producer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }
    @Override
    public void run(){
        while (true){
            try {
                System.out.println("Producer Produced: " + value);
                queue.put(value++);
                Thread.sleep(1000);
            }catch (Exception ignored){
                Thread.currentThread().interrupt();
                System.out.println("Producer Interrupted");
            }
        }
    }
}
class Consumer implements Runnable{
    private BlockingQueue<Integer> queue;
    private int value = 0;
    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }
    @Override
    public void run(){
        while (true){
            try {
                Integer value = queue.take();
                System.out.println("Consumer Consumed: " + value);
                queue.put(value);
                Thread.sleep(2000);
            }catch (Exception ignored){
                Thread.currentThread().interrupt();
                System.out.println("Consumer Interrupted");
            }
        }
    }
}
public class BlockingQueueDemo {
    public static void main(String[] args){
        //Thread Safe Queue unlike dequeue , priority queue ,
        //wait for queue to become non-empty / wait for space
        //simplify concurrency like producer - consumer
        //standard queue --> immediately
        //empty --> remove(no waiting)
        //full --> add(no waiting)
        //blocking queue
        //put --> blocks if the queue is full until space become available
        //take --> blocks if the queue is empty until an element become available
        //offer --> waits for space to become avaiable , up to the specified timeout

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);//use when less threads occurs
        // A Bounded, Blocking queue backed by circular array
        // low memory overhead
        // uses a single lock for both enqueue and dequeue operations
        // more threads --> problems
        Thread producer = new Thread(new Producer(queue));
        Thread consumer = new Thread(new Consumer(queue));
        producer.start();
        consumer.start();
        BlockingQueue<Integer> queue1 = new LinkedBlockingQueue<>();// use when more threads occurs
        //optionally bounded backed by linkedlist
        //uses two separate locks for enqueue and dequeue operations
        //higher concurrency between producers and consumers
        BlockingQueue<String> queue2 = new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        //unbounded
        //binary heap as array and can grow dynamically
        //head are ordered based on their natural ordering or a provided comparator like priority queue
        //put want block
        queue2.add("Apple");
        queue2.add("Banana");
        queue2.add("Cherry");
        System.out.println(queue2);

    }
}
