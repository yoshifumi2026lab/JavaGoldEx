package sprint2.BlackBook.Chap3_JavaStreamAPI.question5;

import java.util.Optional;

/**
 * 
 * ifPresent Consumer型のラムダ式を受け取る
 * 値を持っていれば引数に渡して実行
 */
public class Sample {
    public static void main(String[] args) {
        Optional<String> sample = Optional.of("test");
        sample.ifPresent((str) -> System.out.println(str));
    }
}
