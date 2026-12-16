package CF;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;

public class IteratorDemi {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
      list.add(1);
      list.add(2);
      list.add(3);
      for(int i:list){
          System.out.println(i);
      }
      Iterator<Integer> iterator = list.iterator();
      while (iterator.hasNext()){
          System.out.println(iterator.next());
      }
      //Removing Element with standard list
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list.add(3);
        Iterator<Integer> itr = list1.iterator();
        while (itr.hasNext()){
            int num = itr.next();
            if(num % 2 == 0){
                itr.remove();
            }
        }
        System.out.println("After itr.remove () on ArrayList: " + list1);

        List<Integer> Copylist1 = new CopyOnWriteArrayList<>();
        Copylist1.add(1);
        Copylist1.add(2);
        Copylist1.add(3);
        Iterator<Integer> Copyitr = list1.iterator();
        while (Copyitr.hasNext()){
            int num = Copyitr.next();
            if(num % 2 == 0){
                itr.remove();
            }
        }
        System.out.println("After itr.remove () on CopyArrayList: " + Copyitr);
//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i:list){
//            System.out.println(i);
//        }
//        Iterator<Integer> iterator = list.iterator();
//        while (iterator.hasNext()){
//            System.out.println(iterator.next());
//        }
//        List<Integer> num = new CopyOnWriteArrayList<>();
//        num.add(1);
//        num.add(2);
//        num.add(3);
//        Iterator<Integer> itr = num.iterator();
//        while(itr.hasNext()){
//            Integer number = itr.next();
//            if(number % 2 == 0){
//                itr.remove();
//            }
//        }
//        System.out.println(num);

    }
}
