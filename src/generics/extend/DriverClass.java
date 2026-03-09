package generics.extend;

import java.util.Arrays;
import java.util.List;

public class DriverClass {
    public static void main(String[] args) {
        /*Calculator c = new Calculator();
        System.out.println(c.add(1,2));
        System.out.println(c.add(1.9,2.3));*/

          List<Integer> intList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Double> doubleList = Arrays.asList(1.3,2.0,3.4,5.6,7.8,8.9);

        PrintNumbers printNumbers = new PrintNumbers();
        printNumbers.print(intList);
        printNumbers.print(doubleList);

    }
}
