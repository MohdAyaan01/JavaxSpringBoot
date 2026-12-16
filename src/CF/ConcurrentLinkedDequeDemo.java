package CF;

import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

//public class ConcurrentLinkedDequeDemo {
//    public static void main(String[] args){
//        //non - blocking , thread safe double ended queue
//        //CAS
//        ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();
//        deque.add("Element");
//        deque.addFirst("Element0");
//        deque.addLast("Elemenst2");
//        System.out.println(deque);
//
//        String First = deque.removeFirst();
//        String Last = deque.removeLast();
//    }
//}

public class ConcurrentLinkedDequeDemo {
    public static void main(String[] args){
        ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();
        deque.add("Element1");
        deque.addFirst("Element0");
        deque.addLast("Element2");
        System.out.println(deque);

        String First = deque.removeFirst();
        String Last = deque.removeLast();
        System.out.println(First);
        System.out.println(Last);
    }
}