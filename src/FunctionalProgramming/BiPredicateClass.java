package FunctionalProgramming;

import java.util.function.BiPredicate;
public class BiPredicateClass {
    public static void main(String[] args) {
        // Example 1: Check if sum of two numbers is even
        BiPredicate<Integer,Integer> biPredicate = (a,b) ->(a+b) % 2==0;

        System.out.println(biPredicate.test(1,2));

        // Example 2: Check if one string starts with another
        BiPredicate<String,String> startsWith = (str,prefix)->str.startsWith(prefix);
        System.out.println(startsWith.test("Dhanush","Dhanu"));

        //example for checkong string and integer

        BiPredicate<Integer,String> checkedCondition = (number,str )->{
            return number<10 && str.length()>5;
        };

        System.out.println(checkedCondition.test(12,"djdhiureerreu"));



    }
}
