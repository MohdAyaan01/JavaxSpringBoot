package CF;

import java.util.Comparator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
/*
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
*/


class Producer implements Runnable{
    private final BlockingQueue<Integer> queue;
    private int value = 0;
    public Producer(BlockingQueue<Integer>queue){
        this.queue = queue;
    }

    @Override
    public void run() {
     try {
         while (!Thread.currentThread().isInterrupted()){
             int item = value++;
             queue.put(item);//Block If Queue is Full
             System.out.println("Producer Produced: " + item);
             Thread.sleep(1000);
         }
     }catch (InterruptedException e){
         Thread.currentThread().isInterrupted();
         System.out.println("Producer Interrupted");
     }
    }
}
class Consumer implements Runnable{
    private final BlockingQueue<Integer> queue;
    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }
    @Override
    public void run() {
        try{
            while (!Thread.currentThread().isInterrupted()){
                Integer item = queue.take();
                System.out.println("Consumer Consumed " + item);
                Thread.sleep(2000);
            }
        }catch (InterruptedException e){
            Thread.currentThread().isInterrupted();
            System.out.println("Consumer Interrupted");
        }
    }
}
public class BlockingQueueDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> boundedQueue = new ArrayBlockingQueue<Integer>(5);
        Thread producer = new Thread(new Producer(boundedQueue),"Producer -1");
        Thread consumer = new Thread(new Consumer(boundedQueue),"Consumer -1");
        producer.start();
        consumer.start();
        //Two Lock Queue (Optionally Bounded, e:g, new LinkedBlockQueue<>(1000)
        BlockingQueue<Integer> linkedQueue = new LinkedBlockingQueue<>();
        linkedQueue.offer(42);


        //Un Bounded Queue Priority Queue(Reverse Alphabetical Order)
        BlockingQueue<String> priorityQueue = new PriorityBlockingQueue<>(11,Comparator.reverseOrder());
        priorityQueue.put("Apple");
        priorityQueue.put("Banana");
        priorityQueue.put("Mango");
        while (!priorityQueue.isEmpty()){
            System.out.println("Priority Polled: " + priorityQueue.poll());
        }
    }
}
