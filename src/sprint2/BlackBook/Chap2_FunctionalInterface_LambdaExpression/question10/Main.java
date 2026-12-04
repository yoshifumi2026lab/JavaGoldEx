package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question10;

import java.util.function.Consumer;

/**
 * 
 * 要約
 * Consumer（消費者）
 * 引数を受け取って消費(処理)する関数
 */
public class Main {
    public static void main(String[] args) {
        Consumer<String> func = str -> {
            System.out.println("Hello" + str);
        };
    }
}
