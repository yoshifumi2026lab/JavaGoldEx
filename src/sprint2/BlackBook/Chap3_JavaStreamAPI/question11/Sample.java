package sprint2.BlackBook.Chap3_JavaStreamAPI.question11;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * 
 * BaseStream ストリームの共通した機能
 * Stream<T> ← 参照型のストリーム IntStream LongStream DoubleStream サブインターフェース
 */
public class Sample {
    public static void main(String[] args) {
        String[] array = { "A", "B", "C" };
        Stream<String> stream = Arrays.stream(array);

        // プリミティブ型
        int[] arrayInt = { 1, 2, 3, 4, 5 };
        IntStream intStream = Arrays.stream(arrayInt);
    }
}
