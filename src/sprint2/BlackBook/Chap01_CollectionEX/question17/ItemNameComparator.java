package sprint2.BlackBook.Chap01_CollectionEX.question17;

import java.util.Comparator;

import sprint1.BlackBook.collection.question16.Item;

/*
*   要点
*   Comparatorインターフェースのcompareは２つの引数を受け取る
*/
public class ItemNameComparator implements Comparator<Item> {
    @Override
    public int compare(Item a, Item b) {
        return a.getName().compareTo(b.getName());
    }
}
