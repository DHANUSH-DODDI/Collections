package generics.GenericsMethods;

import java.util.ArrayList;
import java.util.*;

public class DriverClass {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(12);
        list.add(3);

        //PrintingValues Printer;
        PrintingValues pp = new PrintingValues();
        pp.printList(list);
        List<Double> list1 = new ArrayList<>();
        list1.add(10.34);
        list1.add(12.45);
        list1.add(3.45);
        pp.printList(list1);
    }


}
