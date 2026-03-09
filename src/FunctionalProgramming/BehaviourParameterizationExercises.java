package FunctionalProgramming;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BehaviourParameterizationExercises {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Consumer<Integer> printing  = x -> System.out.print(x + " ");

        List<Integer> newList = mapAndCreation(numbers,x->x*x);

        List<Integer> newList1 = mapAndCreation(numbers,x->x*x*x);


        newList.forEach(printing);
        System.out.println(" ");
        newList1.forEach(printing);



    }
    public static List<Integer> mapAndCreation(List<Integer> numbers , Function<? super Integer, ? extends Integer> squares){
        return numbers.stream()
                .map(squares)
                .collect(Collectors.toList());

    }
}
