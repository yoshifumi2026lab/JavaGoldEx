package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question16;

import java.util.function.BiPredicate;

/**
 * 
 * 要点
 * 引数を２つ受け取る
 */
public class BiSample {
    public static void main(String[] args) {
        BiPredicate<String, String> b = (str, suffix) -> str.endsWith(suffix);
        System.out.println(b.test("Sample.class", "class"));
    }
}
