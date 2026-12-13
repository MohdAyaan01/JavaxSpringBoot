package CF;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class IteratorDemi {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i:list){
            System.out.println(i);
        }
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
        List<Integer> num = new CopyOnWriteArrayList<>();
        num.add(1);
        num.add(2);
        num.add(3);
        Iterator<Integer> itr = num.iterator();
        while(itr.hasNext()){
            Integer number = itr.next();
            if(number % 2 == 0){
                itr.remove();
            }
        }
        System.out.println(num);

    }
}
