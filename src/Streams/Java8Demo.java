package Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Demo {
    public Java8Demo() {
    }

    public static void main(String[] args){
        //Streams

        //Java 8 --> Minimal Code, Functional Programming Introduce
        //Java 8 --> Lambda Expression, Streams, Date & Time API

        //Lambda Expression
        //Lambda Expression is an anonymous function (No Name, No Return Type, No Access Modifier)
        Thread T1 = new Thread(()->{
            System.out.println("Hello");
        });
        MathOperation sumOperation = ( a, b) -> a + b;
        MathOperation subtractOperation = (a , b) -> a - b;
        int res = subtractOperation.operate(1,2);
        System.out.println(res);

        //Predicate --> Functional Interface(Boolean Value Function), holds conditions
        Predicate<Integer> isEver = x -> x % 2 == 0;
        System.out.println(isEver.test(4));
        Predicate<String> isWordStartingWithA = x -> x.startsWith("a");
        Predicate<String> isWordEndWithT = x -> x.endsWith("t");
        Predicate<String> and = isWordStartingWithA.and(isWordEndWithT);
        System.out.println(and.test("Ankit"));
        //System.out.println(isWordStartingWithA.test("Ayaan"));

        //Function --> Work for you
        Function<Integer,Integer> doubleIt = x -> 2 * x;
        Function<Integer,Integer> tripleIt = x -> 3 * x;
        System.out.println(doubleIt.andThen(tripleIt).apply(20));
        System.out.println(tripleIt.andThen(doubleIt).apply(20));//same
        System.out.println(doubleIt.compose(tripleIt).apply(20));//same
        System.out.println(tripleIt.apply(100));

        Function<Integer,Integer> identity = Function.identity();
        Integer res2 = identity.apply(5);
        System.out.println(res2);

        //Consumer
        Consumer<Integer> consumer = x ->System.out.println(x);
        consumer.accept(5);
        List<Integer> list = Arrays.asList(1,2,3);
        Consumer<List<Integer>> printList = x ->{
            for(int i:x){
                System.out.println(i);
            }
        };
        printList.accept(list);

        //Supplier
        Supplier<String> giveHelloWorld = () -> "Hello World";
        System.out.println(giveHelloWorld.get());

        //Combined Example
        Predicate<Integer> predicate = x -> x % 2 == 0;
        Function<Integer,Integer> function = x -> x * x;
        Consumer<Integer> consumerr = x -> System.out.println(x);
        Supplier<Integer> supplier = () -> 100;

        if(predicate.test(supplier.get())){
            consumerr.accept(function.apply(supplier.get()));
        }
        //BiPredicate , BiConsumer , BiFunction
        BiPredicate<Integer,Integer> isSumEven = (x,y) -> (x+y) % 2 == 0;
        System.out.println(isSumEven.test(5,5));
        BiConsumer<Integer,String> biConsumer = (x , y) -> {
            System.out.println(x);
            System.out.println(y);
        };
        BiFunction<String,String,Integer> biFunction = (x , y) -> (x + y).length();
        System.out.println(biFunction.apply("a","bc"));
        //UnaryOperator , BinaryOperator
        UnaryOperator<Integer> a = x -> 2 * x;
        BinaryOperator<Integer> b = (x , y) -> x + y;

        //Method Reference --> Use method without invoking & in place of lambda expression
        List<String> arrays = Arrays.asList("A","B","C");
        arrays.forEach(System.out::println);//:: is called method reference
        //Constructor Reference
        List<String> names = Arrays.asList("O,R,I");
        List<MobilePhone> collected = names.stream().map(MobilePhone::new).collect(Collectors.toList());

    }
}
class MobilePhone{
    String Name;

    public MobilePhone(String name) {
        this.Name = name;
    }
}
/*
class Task implements Runnable{
    @Override
    public void run() {
        System.out.println("Hello");
    }
}*/
@FunctionalInterface
interface MathOperation{
    int operate(int a, int b);

}
