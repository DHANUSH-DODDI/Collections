package generics.GenericClass;

public class Box <T>{
    private T id;
    private String name;

    public void setId(T id){
        this.id = id;
    }
    public T getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

}
