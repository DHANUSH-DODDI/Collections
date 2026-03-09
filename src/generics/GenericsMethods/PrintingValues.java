package generics.GenericsMethods;

import java.util.List;

public class PrintingValues {
    public  <T> void printList(List<T> list) {
        for (T element : list) {
            System.out.println(element);
        }
    }
}
