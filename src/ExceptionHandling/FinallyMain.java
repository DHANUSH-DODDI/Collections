package ExceptionHandling;

import java.util.Scanner;

public class FinallyMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{

            int[] numbers = new int[5];
            int number = numbers[5];
        }
        catch (ArrayIndexOutOfBoundsException ex){
            System.out.println("Array index out of bounds");
            ex.printStackTrace();
        }
        finally{
            System.out.println("Finally Main Method");
        }


    }

}
