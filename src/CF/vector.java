package CF;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Vector;

//public class vector {
//    public static void main(String[] args){
//        Vector<Integer> vector = new Vector<>(5,3);
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        System.out.println(vector.capacity());
//        vector.add(1);
//        System.out.println(vector.capacity());
//        vector.add(1);
//        vector.add(1);
//        System.out.println(vector.capacity());
//        vector.add(1);
//        System.out.println(vector.capacity());
//        LinkedList<Integer> linkedList = new LinkedList<>();
//        linkedList.add(1);
//        linkedList.add(2);
//        linkedList.add(3);
//        Vector<Integer> vector1 = new Vector<>(Arrays.asList(2,3,4));
//        System.out.println(vector1);
//        for(int i=0; i<=vector1.lastElement(); i++){
//            System.out.println(vector1.get(i));
//        }
//        linkedList.clear();
//        System.out.println(vector1);
//    }
//}

//public class vector {
//    public static void main(String[] args){
//        Vector<Integer> list = new Vector<>();
//        Thread t1 = new Thread(()->{
//            for(int i=0; i<1000; i++){
//                list.add(i);
//            }
//        });
//        //instant
//        Thread t2 = new Thread(()->{
//            for(int i=0; i<1000; i++){
//                list.add(i);
//            }
//        });
//        t1.start();
//        t2.start();
//        try{
//         t1.join();
//         t2.join();
//        }catch (InterruptedException e){
//            e.printStackTrace();
//        }
//        System.out.println("Size Of List." + list.size());//2000
//    }
//}

//public class vector {
//    public static void main(String[] args){
//        Vector<Integer> vector = new Vector<>(5,3);
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        System.out.println(vector.capacity());
//        vector.add(1);
//        System.out.println(vector.capacity());
//        vector.add(1);
//        vector.add(1);
//        vector.add(1);
//        System.out.println(vector.capacity());
//        Vector<Integer> vector1 = new Vector<>(Arrays.asList(2,3,4)) ;
//        System.out.println(vector1);
//        for(int i=0; i<vector1.lastElement(); i++){
//            System.out.println(vector1.get(i));
//        }
//        System.out.println(vector1);
//    }
//}

public class vector {
    public static void main(String[] args){
        Vector<Integer> vector = new Vector<>();
        Thread T1 = new Thread(()->{
           for(int i=0; i<1000; i++){
               vector.add(i);
           }
        });
        Thread T2 = new Thread(()->{
            for(int i=0; i<1000; i++){
                vector.add(i);
            }
        });
        T1.start();
        T2.start();
        try{
            T1.join();
            T2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Size Of List" + vector.size());
    }
}