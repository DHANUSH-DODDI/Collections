package ExceptionHandling;

public class ExecptionHandlingDriver {
    public static void main(String[] args) {
       method1();
       System.out.println("main Done");

    }
    private static void method1(){
        try{
//            String name = null;
//            name.length();
            int[] arr={1,2};
            System.out.println(arr[3]);
        }
        catch(NullPointerException ex){
            ex.printStackTrace();

        }
        catch (ArrayIndexOutOfBoundsException ex){
            System.out.println("Array index out of bounds");
            ex.printStackTrace();
        }
        catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
