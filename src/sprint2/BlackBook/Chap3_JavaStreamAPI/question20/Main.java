package sprint2.BlackBook.Chap3_JavaStreamAPI.question20;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * 
 * 引数にComparator
 * 
 * Comparator：関数型インターフェース
 * compare()：Comparatorの抽象メソッド
 * compareTo()：Stringクラスが実装しているメソッド
 * 
 * 
 * String クラスは Comparable<String> インターフェースを実装している。 compareTo()：抽象メソッド
 */

public class Main {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("B", "A", "D", "C");
        Optional<String> result = list.stream().max((a, b) -> a.compareTo(b));
        result.ifPresent(System.out::println);
    }
}
