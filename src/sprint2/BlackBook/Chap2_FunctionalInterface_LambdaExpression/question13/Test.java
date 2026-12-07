package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question13;

import java.util.HashMap;
import java.util.function.BiConsumer;

/**
 * 
 * 要点
 * 引数を２つ受け取る
 */
public class Test {
    public static void main(String[] args) {
        var map = new HashMap<String, Integer>();
        BiConsumer<String, Integer> by = map::put;
        BiConsumer<String, Integer> bi = (k, v) -> map.put(k, v);

        bi.accept("apple", 3);
        bi.accept("orange", 2);

        System.out.println(map);
    }
}
