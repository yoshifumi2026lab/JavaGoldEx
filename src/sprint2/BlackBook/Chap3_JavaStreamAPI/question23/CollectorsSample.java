package sprint2.BlackBook.Chap3_JavaStreamAPI.question23;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 
 * collect()：結果をListにまとめる
 * Collectors.toList()：Listに収集するためのCollectorを提供
 * 
 * Collector インターフェース（設計図）
 * Collectors Collectorを提供するクラス
 * 
 * collect()：要素をコレクションなどに収集する終端操作 *
 * Collectors.toList()：Listに収集
 * Collectors.toSet()：Setに収集
 * Collectors.toMap()：Mapに収集
 */
public class CollectorsSample {
    public static void main(String[] args) {
        List<Item> list = Arrays.asList(
                new Item(1, ItemType.BOOK, "JAVA", 1980),
                new Item(2, ItemType.BOOK, "Lambda", 2980),
                new Item(3, ItemType.MAGAZINE, "Software", 980),
                new Item(4, ItemType.MAGAZINE, "Test", 1280));

        List<Item> books = list.stream().filter(item -> item.getType() == ItemType.BOOK).collect(Collectors.toList());

        books.forEach(System.out::println);
    }
}
