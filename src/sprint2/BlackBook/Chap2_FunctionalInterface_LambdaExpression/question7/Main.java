package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question7;

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Function<String, Integer> func = (str) -> {
            return Integer.parseInt(str);
        };
        System.out.println(func.apply("100") * 2);
    }
}
