package generics;

public class GenericsDriver {
    public static void main(String[] args) {
        CustomClass<String>cc = new CustomClass<>();
        cc.addElement("dhanush");
        cc.removeElement("sed");
        String value=cc.get(0);
        System.out.println(value);
        CustomClass<Integer>cc1 = new CustomClass<>();
        cc1.addElement(101);
        cc1.removeElement(103);
        Integer number=cc1.get(0);
        System.out.println(number);
    }
}
