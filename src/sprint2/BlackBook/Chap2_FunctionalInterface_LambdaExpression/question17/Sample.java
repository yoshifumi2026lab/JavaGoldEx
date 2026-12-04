package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question17;

import java.util.function.Function;

/**
 * 
 * 要点
 * Functionの抽象メソッド => R apply(T t);
 * 
 */
public class Sample {
    public static void main(String[] args) {
        Function<String, Integer> f = x -> x.length();
        System.out.println(f.apply("sample"));
    }
}
