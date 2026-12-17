package sprint2.BlackBook.Chap3_JavaStreamAPI.question9;

import java.util.List;

/**
 * 
 * Iterable：拡張for文で繰り返し処理できるようにするインターフェース
 * forEach()を持つ
 * 
 * forEach()：Iterableに定義されたデフォルトメソッド
 * 
 * Consumer：各要素を受け取って処理する関数型インターフェースSmaple
 */
public class Smaple {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5);
        // for (Integer num : list) {
        // System.out.println(num);
        // }
        list.forEach(x -> System.out.println(x));
        list.forEach(System.out::println);
    }
}
