package sprint2.BlackBook.Chap3_JavaStreamAPI.question17;

import java.util.Arrays;
import java.util.List;

/**
 * 
 * sorted 引数Comparator<Item>を受け取る
 * Comparator：2つのオブジェクトを比較する仕組み
 * compare()：Comparatorの抽象メソッド
 * ompareTo()：String自身が持つ比較メソッド
 */
public class SortSample {
    public static void main(String[] args) {
        List<Item> list = Arrays.asList(
                new Item("A"),
                new Item("C"),
                new Item("B"));
        list.stream()
                .sorted((a, b) -> a.getName().compareTo(b.getName()))
                .forEach(System.out::println);
    }
}
