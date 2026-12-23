package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOperation {
    public static void main(String[] args){
        //Intermediate Operations transform a stream into another stream
        // they are lazy, meaning they don't execute until a terminal operation is invoked
        List<String> list = Arrays.asList("A","A","B","C","D");
        Stream<String> filteredStream = list.stream().filter(x->x.startsWith("A"));
        //No Filtering at this point
        long res = list.stream().filter(x->x.startsWith("A")).count();
        System.out.println(res);

        //2. Map
        Stream<String> stringStream = list.stream().map(String::toUpperCase);

        //3. Sorted
        Stream<String> sortedStream = list.stream().sorted();
        Stream<String> sortedStreamUsingComparator = list.stream().sorted((a,b)->a.length()-b.length()) ;
        //4.distinct
        System.out.println(list.stream().filter(x -> x.startsWith("A")).distinct().count());

        //5.Limit
        System.out.println(Stream.iterate(1,x->x+1).limit(100));

        //6. skip
        System.out.println(Stream.iterate(1,x->x+1).skip(10).limit(100).count());
    }
}
