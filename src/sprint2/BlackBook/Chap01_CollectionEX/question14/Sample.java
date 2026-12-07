package sprint2.BlackBook.Chap01_CollectionEX.question14;

import java.util.Map;
import java.util.HashMap;

/*
*   要点
*   Map 一意なキーとひも付けられた値のペア要素を扱う
*/
public class Sample {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        map.put("ONE", 1);
        map.put("TWO", 2);
        map.put("THREE", 3);

        map.keySet().stream().forEach(key -> {
            System.out.println(map.get(key));
        });
    }
}
