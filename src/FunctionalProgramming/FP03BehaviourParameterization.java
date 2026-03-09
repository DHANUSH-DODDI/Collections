package FunctionalProgramming;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;

public class FP03BehaviourParameterization {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 4, 4, 3, 2, 3);

        Consumer<Integer> printing = x -> System.out.print(x + " ");

        //Predicate<? super Integer> isEven = x -> (Integer)x % 2 == 0;
       // Predicate<? super Integer> isOdd = x -> (Integer)x % 2 != 0;

        //printNumbers(numbers,x->x%2==0,printing);

        // Using behavior parameterization
//        printNumbers(numbers, isEven, printing);
//        System.out.println();
//        printNumbers(numbers, isOdd, printing);
        BinaryOperator<Integer> sum = (x,y)->x+y;

        int sum1= numbers.stream().reduce(0,sum);
        System.out.println(sum1);

        Supplier<Integer>randomSupplier = ()-> {
            Random random = new Random();
            return random.nextInt(1000);

        };

        System.out.println(randomSupplier.get());

        UnaryOperator<Integer> randomUnaryOperator = x -> x*10 ;
        System.out.println(randomUnaryOperator.apply(10));

    }

    // Behavior parameterization method
    public static void printNumbers(List<Integer> numbers,
                                    Predicate<? super Integer> predicate,
                                    Consumer<Integer> consumer) {
        numbers.stream()
                .filter(predicate)
                .forEach(consumer);
    }

}
