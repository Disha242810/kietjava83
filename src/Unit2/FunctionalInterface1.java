package Unit2;
import java.util.function.*;
import java.lang.Math;
public class FunctionalInterface1 {
    public static void main(String[] args) {
        Predicate<Integer> isEven = n -> n%2 == 0;
        Function<Integer, Integer> square = n -> n*n;
        Consumer<String> display = msg -> System.out.println(msg);
        Supplier<Double> randomValue = () -> Math.random();

        System.out.println("is 8 even? "+ isEven.test(8));
        System.out.println("Square of 78: "+ square.apply(78));
        System.out.println("Hello Functional Interface");
        System.out.println("Random number: "+ randomValue.get());
    }
}
