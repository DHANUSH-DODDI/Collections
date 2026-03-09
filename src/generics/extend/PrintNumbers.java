package generics.extend;

import java.util.List;

public class PrintNumbers {
    public static void print(List<? extends Number> list) {
        for (Number number : list) {
            System.out.println(number);
        }
    }
}
