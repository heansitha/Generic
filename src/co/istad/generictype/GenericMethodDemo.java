package co.istad.generictype;

public class GenericMethodDemo {
    public <T> void print(T data){
        System.out.println("Data is : " + data);
    }
}
