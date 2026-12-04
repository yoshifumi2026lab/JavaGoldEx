package sprint2.BlackBook.Chap01_CollectionEX.question17;

import java.util.Arrays;
import java.util.List;

import sprint1.BlackBook.collection.question16.Item;

public class Sample {
    public static void main(String[] args) {
        Item a = new Item("apple", 100);
        Item b = new Item("orange", 120);
        Item c = new Item("banana", 80);

        List<Item> list = Arrays.asList(a, b, c);
        list.sort(new ItemNameComparator());
        // 関数型インターフェースでも可能
        list.sort((o1, o2) -> {
            return o1.getName().compareTo(o2.getName());
        });
    }
}
