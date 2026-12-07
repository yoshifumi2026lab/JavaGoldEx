package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question22;

import java.util.function.BinaryOperator;

/**
 * 
 * 要点
 * BinaryOperator
 * BiFunctionのサブインターフェース
 * ２つの値を処理して同じ型の結果を戻す処理
 */
public class UseOperator {
    public static void main(String[] args) {
        BinaryOperator<Integer> op = OperatorFactory.add();
        System.out.println(op.apply(10, 20));
    }

}
