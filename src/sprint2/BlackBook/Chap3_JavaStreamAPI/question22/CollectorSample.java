package sprint2.BlackBook.Chap3_JavaStreamAPI.question22;

import java.util.Arrays;
import java.util.List;

/**
 * 
 * collect() は Collector インターフェースを受け取るように設計されている
 * <R, A> R collect(Collector<? super T, A, R> collector);
 */
public class CollectorSample {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("A", "B", "C", "D", "E");

        String result = list.parallelStream().collect(new SampleCollector());
        System.out.println(result);
    }
}
