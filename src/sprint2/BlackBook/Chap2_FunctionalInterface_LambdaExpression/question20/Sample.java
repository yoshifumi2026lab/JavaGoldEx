package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question20;

import java.util.function.UnaryOperator;

/**
 * 
 * 要点
 * 引数の型と戻り値の型が同じ
 * Functionを継承したサブインターフェース
 * Unary（ユナリー）：1つの、単項の
 * Operator（オペレーター）：演算子、操作するもの
 * 1つの引数を受け取り、同じ型の値を返す関数型インターフェース
 * 単項演算子：1つの値に対して操作する演算子（例：++、!、-）
 */
public class Sample {
    public static void main(String[] args) {
        UnaryOperator<Integer> increment = x -> ++x;
        System.out.println(increment.apply(10));

        UnaryOperator<Integer> twice = x -> x * 2;
        System.out.println(twice.apply(10));
    }

}
