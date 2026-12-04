package sprint2.BlackBook.Chap01_CollectionEX.question13;

import java.util.Set;
import java.util.TreeSet;

/*
*   要点
*   TreeSetは自然順序で並び替えるか、引数で渡されたComparatorのアルゴリズムに従う。
*/
public class Sample {
    public static void main(String[] args) {
        Set<String> set = new TreeSet<>();

        set.add("B");
        set.add("D");
        set.add("A");
        set.add("C");
        set.add("A");

        set.stream().forEach(System.out::println);
    }
}
