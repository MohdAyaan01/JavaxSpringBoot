package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args){
        //Featured Introduced in java 8
        //Process Collections Of Data In A Functional And Declarative Manner
        //Simplify data processing
        //Embrace Functional programming
        //Improve Readability and MaintainAbility
        //Enable Easy Parallelism

        //What is stream?
        //a sequence of elements supporting functional and declarative programming

        //how to use streams?
        //source, intermediate operations & terminal operation
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        System.out.println(numbers.stream().filter(x-> x % 2 ==0).count());

        //Creating Streams
        //1. From Collections
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        Stream<Integer> stream = list.stream();
        //2. From Arrays
        String[] array = {"a","b","c"};
        Stream<String> stream1 = Arrays.stream(array);
        //3. Using Stream.of()
       Stream<String> stream2 = Stream.of("a","b");
       //4. Infinite Streams
       Stream<Integer> stream3 =  Stream.generate(() -> 1).limit(100);
       Stream.iterate(1,x->x+1).limit(100);
    }
}
