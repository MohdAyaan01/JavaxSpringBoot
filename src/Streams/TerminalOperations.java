package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperations {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,3);
        // 1.Collect
        list.stream().skip(1).collect(Collectors.toList());
        list.stream().skip(1).toList();

        //2. ForEach
        list.stream().forEach(x-> System.out.println(x));

        //3. Reduce : Combines Element To Produce A Single Result
        Optional<Integer> optionalInteger = list.stream().reduce(Integer::sum);
        System.out.println(optionalInteger.get());

        //4. Count

        //5. AnyMatch, AllMatch, NoneMatch
        boolean b = list.stream().anyMatch(x -> x % 2 ==0);
        System.out.println(b);
        boolean b1 = list.stream().allMatch(x->x>0);
        System.out.println(b1);
        boolean b2 = list.stream().noneMatch(x-> x <0);
        System.out.println(b2);

        //6. FindFirst, FindAny
        System.out.println(list.stream().findFirst().get());
        System.out.println(list.stream().findAny().get());

        //Examples: Filtering And Collecting Names
        List<String> name = Arrays.asList("Ayaan","Bob","Charlie","David");
        System.out.println(name.stream().filter(x->x.length()>3).toList());

        //Example : Squaring And Sorting Numbers
        List<Integer> numbers = Arrays.asList(5,2,9,1,6);
        System.out.println(numbers.stream().map(x-> x*x).sorted().toList());

        List<Integer> Integer = Arrays.asList(1,2,3,4,5);
        System.out.println(Integer.stream().map(x->x+x).sorted().toList());

        //Example : Counting Occurrences Of a Character
        String Sentence = "Muhammad Ayaan Siddiqui";
        System.out.println(Sentence.chars().filter(x->x == 'a').count());

        //StateFull & StateLess

    }
}
