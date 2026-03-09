package generics.extend;

public class Calculator {
    public <T extends Number>double add(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
}
