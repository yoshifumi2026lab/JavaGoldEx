package sprint2.BlackBook.Chap3_JavaStreamAPI.question16;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * findAny() シングルスレッドは基本先頭 マルチスレッドでは保証されない
 * findFirst() 先頭要素を取得
 */
public class Test {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 5, 5);
        list.parallelStream().findAny().ifPresent(System.out::println);

        list.parallelStream().findFirst().ifPresent(System.out::println);

        System.out.println("-----");
        String[] array = { "A", "B", "C" };
        Stream<String> stream = Arrays.stream(array);
        Optional<String> result = stream.findAny();
        result.ifPresent(System.out::println);
    }
}
