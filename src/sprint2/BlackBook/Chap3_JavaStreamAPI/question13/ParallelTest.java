package sprint2.BlackBook.Chap3_JavaStreamAPI.question13;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * 
 * parallelStreamメソッド 並列モードON
 */
public class ParallelTest {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("A", "B", "C", "D", "E");
        // 並列モードON（まだ処理は実行されない）
        Stream<String> stream = list.parallelStream();

        // 終端操作が呼ばれて初めて処理される
        stream.forEach(System.out::println);

        // ※forEach() で終端操作が実行されたため、Streamは再利用できなくなっている
        // 元のストリームの順序に従って処理
        stream.forEachOrdered(System.out::println);
    }
}
