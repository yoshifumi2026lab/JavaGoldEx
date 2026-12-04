package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question6;

import java.util.function.Supplier;

/**
 * 
 * 要点
 * Supplier（提供者）
 * 引数を受け取らずに何らかの結果のみを返す
 */
public class Main {
    public static void main(String[] args) {
        Supplier<String> func = () -> {
            return "Hello,Lambda";
        };
        System.out.println(func);
    }
}
