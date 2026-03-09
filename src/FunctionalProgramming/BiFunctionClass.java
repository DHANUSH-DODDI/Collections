package FunctionalProgramming;
import java.util.function.BiFunction;
public class BiFunctionClass {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> add = (a,b)->a+b;
        System.out.println(add.apply(12,5));

        BiFunction<String,String,String> concat = (s1,s2)->s1+s2;
        System.out.println(concat.apply("hello","world"));

        BiFunction<Integer,Integer,Integer> max = (a,b)-> a>b?a:b;
        System.out.println(max.apply(12,5));



    }
}
