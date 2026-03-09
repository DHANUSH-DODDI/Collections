package ExceptionHandling;

public class CheckedException {
    public static void main(String[] args) {
        try {
            System.out.println("sleeping...");
            Thread.sleep(2000);
            System.out.println("Awake...");

        }
        //this catch will not get executed because there is no exception handked by try block
        catch(Exception e){
            System.out.println("Exception...");
        }
    }
}
