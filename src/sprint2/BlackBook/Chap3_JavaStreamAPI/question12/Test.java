package sprint2.BlackBook.Chap3_JavaStreamAPI.question12;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

/**
 * 
 * ストリーム内の要素はコレクションが保持している順に処理します。
 */
public class Test {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("E");
        set.add("D");
        set.add("C");
        set.add("B");
        set.add("A");
        Stream<String> stream = set.stream();
        stream.forEach(System.out::println);
    }
}
