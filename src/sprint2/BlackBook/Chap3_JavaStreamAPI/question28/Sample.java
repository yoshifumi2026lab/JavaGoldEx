package sprint2.BlackBook.Chap3_JavaStreamAPI.question28;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * 
 * IllegalStateException
 * 
 * 終端操作は１回しか呼び出せません
 * ストリームパイプラインは終端操作を実行するまでの中間操作を含めた一連の処理のながれを表す
 */
public class Sample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3);
        Stream<Integer> stream = list.stream();
        System.out.println(stream.count());
        stream.forEach(System.out::println);
    }
}
