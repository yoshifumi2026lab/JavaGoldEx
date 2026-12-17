package sprint2.BlackBook.Chap3_JavaStreamAPI.question14;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * 中間操作のfilterメソッドはPredicate型の引数を受け取る
 * 
 * - Stream<Integer> → ラッパークラス
 * - IntStream → プリミティブ型
 */
public class FilterSample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Stream<Integer> a = list.stream();
        Stream<Integer> b = a.filter(x -> x % 2 == 0);

        list.stream()
                .filter(x -> x > 5)
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);
    }

}
