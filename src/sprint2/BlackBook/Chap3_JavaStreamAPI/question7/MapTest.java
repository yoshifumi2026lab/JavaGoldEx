package sprint2.BlackBook.Chap3_JavaStreamAPI.question7;

import java.util.Optional;

/**
 * 
 * mapメソッドはFunction型の引数を受け取る
 * 空だった場合は空のOptionalを生成する
 */
public class MapTest {
    public static void main(String[] args) {
        Optional<String> sample = Optional.of("test");
        Optional<String> result = sample.map(str -> str.toUpperCase());

        System.out.println(sample.get());
        System.out.println(result.get());
    }
}
