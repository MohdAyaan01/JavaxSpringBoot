package CF;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
/*
public class TaskSubmissionSystem {
    private static ConcurrentLinkedQueue<String> taskQueue = new ConcurrentLinkedQueue<>();
    public static void main(String[] args){
        Thread Producer = new Thread(()->{
            while (true) {
                try {
                    taskQueue.add("Task" + System.currentTimeMillis());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        Thread consumer = new Thread(()->{
            while (true) {
            try{
                String task = taskQueue.poll();
                System.out.println("Processing" + task);
            } catch (Exception e) {
                e.printStackTrace();
            }
            }
        });
        Producer.start();
        consumer.start();
    }
}*/
public class TaskSubmissionSystem {
    public static ConcurrentLinkedQueue<String> taskQueue = new ConcurrentLinkedQueue<>();
    public static void main(String[] args){
        Thread Producer = new Thread(()->{
            while (true){
                try{
                    taskQueue.add("Task" + System.currentTimeMillis());
                } catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        Thread Consumer = new Thread(()->{
            while (true){
                try {
                    String task = taskQueue.poll();
                    System.out.println("Processing" + task);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        Producer.start();;
        Consumer.start();
    }
}