package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question18;

import java.util.function.Function;

/**
 * 
 * 要点
 * andThenメソッド 順序処理
 * composeメソッド 逆順序処理
 */
public class Main {
    public static void main(String[] args) {
        Function<Integer, Integer> plus = (x) -> x + 2;
        Function<Integer, Integer> times = (x) -> x * 2;

        Function<Integer, Integer> a = plus.andThen(times);
        Function<Integer, Integer> b = times.andThen(plus);

        System.out.println(a.apply(5));
        System.out.println(b.apply(5));

    }
}
