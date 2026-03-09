package FunctionalProgramming;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class FP03FunctionalInterfaces {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,4,4,3,2,3);

        Predicate<Integer> isEven = n -> n % 2 == 0;

        Function<Integer,Integer> isSquareFn = x->x*x;

        Consumer<Integer> consumer = System.out::println;

        //numbers.stream().filter(isEven).forEach(System.out::println);
        numbers.stream().filter(isEven).map(isSquareFn).forEach(consumer);
    }
}
