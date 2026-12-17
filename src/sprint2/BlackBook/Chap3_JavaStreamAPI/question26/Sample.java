package sprint2.BlackBook.Chap3_JavaStreamAPI.question26;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 
 * partitioningBy()
 * .keySet() Mapのキーだけを取り出す
 */
public class Sample {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("banana", "apple", "orange");
        Stream<String> stream = list.stream();
        Set<Boolean> keys = stream.collect(Collectors.partitioningBy(str -> str.length() > 5)).keySet();
        keys.forEach(System.out::println);

        // Streamは終端操作を1回実行すると再利用できない
        Stream<String> stream2 = list.stream();
        Map<Boolean, List<String>> results = stream2.collect(Collectors.partitioningBy(str -> str.length() > 5));

        results.forEach((key, value) -> System.out.println(key + " = " + value));
    }
}
