package sprint2.BlackBook.JavaStreamAPI.question3;

import java.util.Optional;

/**
 * 
 * orElseGet 引数にSupplier型のラムダを受け取る
 * 
 */
public class GetTest {
    public static void main(String[] args) {
        Optional<String> sample = Optional.empty();
        System.out.println(sample.orElseGet(() -> "hello"));
    }
}
