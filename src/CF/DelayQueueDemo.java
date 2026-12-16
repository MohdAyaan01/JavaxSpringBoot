package CF;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
/*
public class DelayQueueDemo {
    public static void main(String[] args) throws InterruptedException {
        //Thread-Safe unbounded blocking queue
        //elements can only be taken from the queue when their delay has expired
        //useful for scheduling tasks to be executed after a certain delay
        //internally priority queue
        BlockingQueue<DelayedTask> delayedQueue = new DelayQueue<>();
        delayedQueue.put(new DelayedTask("Task 1",5,TimeUnit.SECONDS));
        delayedQueue.put(new DelayedTask("Task 2",5,TimeUnit.SECONDS));
        delayedQueue.put(new DelayedTask("Task 3",5,TimeUnit.SECONDS));

        while (!delayedQueue.isEmpty()){
            DelayedTask task = delayedQueue.take();//block until a task's delay has expired
            System.out.println("Exceuted "+ task.getTaskName()+"at"+System.currentTimeMillis());
        }
    }
}
class DelayedTask implements Delayed{
    private final String taskName;
    private final long startTime;

    public DelayedTask(String taskName, long delay, TimeUnit unit){
        this.taskName = taskName;
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public long getDelay(TimeUnit unit) {
        long remaining = startTime - System.currentTimeMillis();
        return unit.convert(remaining,TimeUnit.MILLISECONDS);
    }

    @Override
    public int compareTo(Delayed o) {
        if(this.startTime < ((DelayedTask) o).startTime){
            return -1;
        }
        if(this.startTime > ((DelayedTask) o).startTime){
            return -1;
        }
        return 0;
    }
    public String getTaskName(){
        return taskName;
    }
}*/

public class DelayQueueDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<DelayedTasks> delayedTasks = new DelayQueue<>();
        delayedTasks.put(new DelayedTasks("Task 1",2,TimeUnit.SECONDS));
        delayedTasks.put(new DelayedTasks("Task 2",5,TimeUnit.SECONDS));
        delayedTasks.put(new DelayedTasks("Task 3",8,TimeUnit.SECONDS));
        while (!delayedTasks.isEmpty()){
            DelayedTasks tasks = delayedTasks.take();
            System.out.println("Executed" + tasks.getTaskName() + "at" + System.currentTimeMillis());
        }
    }
}
class DelayedTasks implements Delayed{
    private final String taskName;
    private final long startTime;
    public DelayedTasks(String taskName, long delay, TimeUnit unit){
        this.taskName = taskName;
        this.startTime = System.currentTimeMillis() + unit.toMillis(delay);
    }
    @Override
    public long getDelay(TimeUnit unit) {
        long remainingMillis = startTime - System.currentTimeMillis();
        return unit.convert(remainingMillis,TimeUnit.MILLISECONDS);
    }

    @Override
    public int compareTo(Delayed other) {
        if(other == this){
            return 0;
        }
        DelayedTasks otherTask = (DelayedTasks) other;
        return Long.compare(this.startTime,otherTask.startTime);
    }
    public String getTaskName(){
        return taskName;
    }
}