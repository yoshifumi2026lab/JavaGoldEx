package sprint2.BlackBook.Chap3_JavaStreamAPI.question18;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 5);
        Stream<String> result = list.stream().map(n -> String.valueOf(n));

        result.forEach(s -> System.out.println("型：" + s.getClass().getName() + ":" + s));
    }
}
