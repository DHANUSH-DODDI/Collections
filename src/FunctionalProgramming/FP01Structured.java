package FunctionalProgramming;

import java.util.List;

public class FP01Structured {
    public static void main(String[] args) {
        printList(List.of(12,3,4,2,3,2));
    }
    private static void printList(List<Integer> list){
        for(int n:list){
            System.out.println(n);
        }
    }
}
