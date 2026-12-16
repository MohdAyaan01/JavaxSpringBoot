package CF;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

public class SynchronizedQueueDemo {
    public static void main(String[] args){
        BlockingQueue<String> queue = new SynchronousQueue<>();
        Thread Producer = new Thread(()->{
           try{
               System.out.println("Producer Has Recieved The Message");
               queue.put("Hello From The Producer");
               System.out.println("Producer Has Transfer The Message");
           }catch (InterruptedException e){
               Thread.currentThread().interrupt();
               System.out.println("Producer Has Interrupted");
           }
        });
        Thread Consumer = new Thread(()->{
            try{
                System.out.println("Consumer Has Recieved The Message");
                queue.put("Hello From Consumer");
                System.out.println("Consumer Has Transfer The Message");
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                System.out.println("Consumer Has Interrupted");
            }
        });
        Producer.start();
        Consumer.start();
    }
}
/*
public class SynchronizedQueueDemo {
    public static void main(String[] args){
        BlockingQueue<String> queue = new SynchronousQueue<>();
        //Each Insert Operation must wait for a corresponding remove operation by another thread and vice versa
        // it cannot store elements, capacity of at most one element
        Thread Producer = new Thread(()->{
            try{
                System.out.println("Consumer is waiting to recieve");
                queue.put("Hello from prodcuer");
                System.out.println("Producer has transferred the message");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer was interrupted");
            }
        });
        Thread consumer = new Thread(()->{
            try{
                System.out.println("Consumer is waiting to recieve");
                String message = queue.take();
                System.out.println("Consumer Received" + message);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer was interrupted");
            }
        });

    }
}*/