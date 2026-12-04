package sprint2.BlackBook.Chap3_JavaStreamAPI.question10;

import java.util.List;

/**
 * 
 * 単純な繰り返しや途中で抜ける処理はfor文、データの抽出・加工はStreamが便利(偶数だけ抽出など filter)。
 * 
 */
public class Samaple {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5);
        list.stream().forEach(System.out::println);
    }
}
