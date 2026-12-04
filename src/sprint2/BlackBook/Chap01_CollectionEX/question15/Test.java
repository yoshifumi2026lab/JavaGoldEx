package sprint2.BlackBook.Chap01_CollectionEX.question15;

import java.util.Map;

/*
*   要点
*   Map.entry() => キーと値のペア（Entry）を作っている。
*/
public class Test {
    public static void main(String[] args) {
        var a = Map.entry(1, "A");
        var b = Map.entry(2, "B");
        var c = Map.entry(3, "C");

        // Mapを作成 Map.ofEntries() ※不変Map map.put(4, "D"); UnsupportedOperationException
        Map<Integer, String> map = Map.ofEntries(a, b, c);
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
