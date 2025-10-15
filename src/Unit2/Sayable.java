package Unit2;

public interface Sayable {
    default void sayMore(){
        System.out.println("Hii I am in Saymore default method");
    }
    void say();
    static void sayLess(){
        System.out.println("this is sayLess method");
    }
}
