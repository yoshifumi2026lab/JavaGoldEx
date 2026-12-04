package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question21;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * 要約
 * default void replaceAll(UnaryOperator<E> operator)
 * リストの値を一律に処理場合に使用
 */
public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        list.replaceAll(x -> x.toUpperCase());
        for (String str : list) {
            System.out.println(str);
        }
    }
}
