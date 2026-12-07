package sprint2.BlackBook.Chap3_JavaStreamAPI.question25;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * groupingBy() がキーの取得・Listの作成・要素の追加をまとめいる
 * 第2引数を省略すると、値は List<T> になる。 今回は指定している
 * 平均を求めるものもある averagingInt averagingLong averagingDouble
 */
public class SummingIntSample {
    public static void main(String[] args) {
        List<Item> list = Arrays.asList(
                new Item(1, ItemType.BOOK, "JAVA", 1980),
                new Item(2, ItemType.BOOK, "Lambda", 2980),
                new Item(3, ItemType.MAGAZINE, "Software", 980),
                new Item(4, ItemType.MAGAZINE, "Test", 1280));

        Map<ItemType, Integer> group = list.stream()
                .collect(Collectors.groupingBy(Item::getType, Collectors.summingInt(Item::getPrice)));

        System.out.println(group);
    }
}
