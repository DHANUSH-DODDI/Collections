package FunctionalProgramming;

import java.util.function.BiConsumer;

public class BiConsumerClass {
    public static void main(String[] args) {
        BiConsumer<String,String> biConsumer = (s1, s2)->{
            System.out.println(s1+s2);
            System.out.println(s2);
        };

        biConsumer.accept("Dhanush","you are great");
    }
}
