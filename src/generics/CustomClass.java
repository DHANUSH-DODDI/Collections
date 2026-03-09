package generics;

import java.util.ArrayList;

public class CustomClass<T>{
    ArrayList<T> list = new ArrayList<>();
    public void addElement(T e){
        list.add(e);
    }
    public void removeElement(T e){
        list.remove(e);
    }
    public String toString(){
        return list.toString();
    }
    public T get(int index){
        return list.get(index);
    }
}
