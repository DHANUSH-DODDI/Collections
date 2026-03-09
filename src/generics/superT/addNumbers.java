package generics.superT;

import java.util.List;

public class addNumbers {
    public static void add(List<? super Number> list){
        list.add(10);
        list.add(2.3);
    }
}
