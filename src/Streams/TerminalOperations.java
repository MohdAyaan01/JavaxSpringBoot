package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperations {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,3);
        // 1.Collect
        list.stream().skip(1).collect(Collectors.toList());
        list.stream().skip(1).toList();
    }
}
