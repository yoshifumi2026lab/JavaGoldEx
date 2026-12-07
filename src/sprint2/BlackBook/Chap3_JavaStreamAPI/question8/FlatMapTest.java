package sprint2.BlackBook.Chap3_JavaStreamAPI.question8;

import java.util.Optional;

/**
 * 
 * map() Optionalの中にOptionalが入る
 * flatMap() Optionalを1つにまとめる
 */
public class FlatMapTest {
    public static void main(String[] args) {
        Optional<String> a = Optional.of("test");
        // Optional<String> b = a.map(str -> test(str));
        Optional<String> c = a.flatMap(str -> test(str));
        System.out.println(c.get());
    }

    private static Optional<String> test(String str) {
        return Optional.of(str.toUpperCase());
    }
}
