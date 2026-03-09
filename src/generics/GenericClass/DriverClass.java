package generics.GenericClass;

public class DriverClass {
    public static void main(String[] args) {
        Box<String> box = new Box<>();
        //box.setId("1");
        box.setName("hello generics code");
        System.out.println(box.getName());

        Box<Integer> box2 = new Box<>();
        box2.setId(1);
        System.out.println(box2.getId());
    }
}
