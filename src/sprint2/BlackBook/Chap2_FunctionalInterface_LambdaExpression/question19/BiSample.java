package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question19;

import java.util.function.BiFunction;

/**
 * 
 * 要点
 * BiFunction
 * ２つの引数を受け取り、結果を戻す
 */
public class BiSample {
    public static void main(String[] args) {
        BiFunction<String, String, String> b = (str, addStr) -> str.concat(addStr);

        String result = b.apply("Hello", "Lambda");
        System.out.println(result);
    }
}
