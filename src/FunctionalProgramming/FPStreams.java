package FunctionalProgramming;

import java.util.ArrayList;
import java.util.List;

public class FPStreams {
    public static void main(String[] args) {
        List<Integer> list = List.of(12,3,4,2,4,5);
        sumOfElementsInArray(list);
    }
    private static void sumOfElementsInArray(List<Integer> list){
       int sum= list.stream()
                .reduce(0,(a,b)->a+b);
        System.out.println(sum);
    }
    private static int sumOfElementsUsingIntInStream(List<Integer> list){
        return list.stream()
                .reduce(0,Integer::sum);
    }

}
