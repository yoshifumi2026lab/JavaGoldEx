package sprint2.BlackBook.Chap3_JavaStreamAPI.question15;

import java.util.Arrays;
import java.util.List;

/**
 * 
 * distinct()が重複判定に hashCode() と equals() を利用
 */
public class Test {
    public static void main(String[] args) {
        List<Value> list = Arrays.asList(
                new Value("A"),
                new Value("B"),
                new Value("C"),
                new Value("A"));

        long size = list.stream().distinct().count();
        System.out.println(size);
    }
}
