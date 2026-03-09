package FunctionalProgramming;

import java.util.List;

public class FP01Exercises {
    public static void main(String[] args) {
        List<Integer> list = List.of(12,3,4,2,3,2,7);

        //printEvenNumbers(list);
        //printOddNumbers(list);
        List<String> courses = List.of("JavaScript","C#","Python","C#");
        //printCourses(courses);
        //printCoursesThatContainsWord(courses);
        //printSquaresOfEvenNumbers(list);
        //printCubesOfOddNumbers(list);
        lengthOfEachCourses(courses);
    }
    private static void printCourses(List<String> courses){
        courses.forEach(System.out::println);
    }

    private static void printCoursesThatContainsWord(List<String> courses){
        courses.stream()
                .filter(course -> course.contains("Java"))
                .forEach(System.out::println);
    }
    private static void lengthOfEachCourses(List<String> courses){
        courses.stream()
                .map(course -> course + ":" + course.length())
                .forEach(System.out::println);
    }
    private static void printEvenNumbers(List<Integer> list){
        list.stream()
                .filter(number->number%2==0)   //lambda expression
                .forEach(System.out::println);
    }
    private static void printOddNumbers(List<Integer> list){
        list.stream()
                .filter(number->number%2!=0)
                .forEach(System.out::println);
    }
    private static void printSquaresOfEvenNumbers(List<Integer> list){
        list.stream()
                .filter(number->number%2==0)
                .map(number->number*number)
                .forEach(System.out::println);
    }
    private static void printCubesOfOddNumbers(List<Integer> list){
        list.stream()
                .filter(number->number%2!=0)
                .map(number->number*number*number)
                .forEach(System.out::println);
    }
}
