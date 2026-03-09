package ExceptionHandling;

class MyResource implements AutoCloseable {
    public void use(){
        System.out.println("use");
    }
    public void close(){
        System.out.println("close");
    }
}
public class TryWithResources {
    public static void main(String[] args) {
        try(MyResource myResource = new MyResource()){
            myResource.use();
        }
    }
}
