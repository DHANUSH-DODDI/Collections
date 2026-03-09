package collections;

import java.util.*;

public class SetRunner {
    public static void main(String[] args) {
//        List<Character>characters = List.of('A','B','A','D','D');
//        Set<Character> set = new LinkedHashSet<Character>(characters);
//
//        System.out.println(set);
        TreeSet<Integer> set = new TreeSet<Integer>(Set.of(12,11,14,15,23,66));
        System.out.println(set);
       set.headSet(23);

    }
}
