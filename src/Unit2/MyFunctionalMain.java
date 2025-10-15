package Unit2;

public class MyFunctionalMain {
    public static void main(String[] args) {
        MethodReference methodReference = new MethodReference();
        Sayable sayable = methodReference::saySomething;
        sayable.say();
        sayable.sayMore();
        Sayable.sayLess();
    }
}
