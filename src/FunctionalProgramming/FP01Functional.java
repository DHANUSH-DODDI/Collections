package FunctionalProgramming;

import java.util.List;

public class FP01Functional {
    public static void main(String[] args) {
       // printList(List.of(12,3,4,2,3,2));
        List<Integer> list = List.of(12,3,4,2,3,2,7);
        //printEvenNumbers(list);
        printOddNumbers(list);
    }
//    public static void print(int number){
//        System.out.println(number);
//    }
    /*private static boolean isEven(int number) {
        return number % 2 == 0;
    }*/
    private static void printList(List<Integer> list){
        //convert list into stream;
        list.stream().forEach(System.out::println);
        //list.stream().forEach(FP01Functional::print);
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
}
