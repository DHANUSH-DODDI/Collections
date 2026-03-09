package FunctionalProgramming;

import java.util.List;
import java.util.stream.Collectors;
import java.util.*;
public class FP02Functional {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12,3,4,2,3,2,7);

        List<Integer> doubleNumbers = doubleList(numbers);

        //System.out.println(doubleNumbers);

        List<Integer> evenNumbers = evenNumberList(numbers);

        //System.out.println(evenNumbers);
        List<String> courses = List.of("JavaScript","C#","Python","C#");


        List<Integer> lengthOfEachCourse = lengthOfTitles(courses);
        System.out.println(lengthOfEachCourse);
    }
    private static List<Integer> lengthOfTitles(List<String> courses){
        return  courses.stream()
                .map(str->str.length())
                .collect(Collectors.toList());
    }
    private static List<Integer>doubleList(List<Integer>numbers){
        return numbers.stream().map(a->a*a)
                .collect(Collectors.toList());
    }
    private static List<Integer> evenNumberList(List<Integer> numbers){
        return numbers.stream()
                .filter(a->a%2==0)
                .collect(Collectors.toList());
    }


}
