package FunctionalProgramming;

import java.util.List;
import java.util.function.Supplier;

public class MethodReferencesClass {
    public static void main(String[] args) {
        List<String> courses = List.of("Spring","Spring  boot","API","DOCKER");

        courses.stream()
                //.map(str->str.toLowerCase())
                .map(String::toUpperCase)
                .forEach(System.out::println);

        Supplier<String> supplier = String::new;
        System.out.println(supplier.get());
    }
}
