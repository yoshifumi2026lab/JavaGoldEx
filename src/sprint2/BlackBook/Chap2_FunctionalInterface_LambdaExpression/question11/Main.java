package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question11;

import java.util.function.Consumer;

/**
 * 
 * 要点
 * accept 受け取るという意味
 */
public class Main {
    public static void main(String[] args) {
        Consumer<String> consumer = x -> System.out.println(x);
        consumer.accept("Hello, Lambda");
    }
}
