package sprint2.BlackBook.Chap3_JavaStreamAPI.question4;

import java.util.Optional;

/**
 * 
 * orElseThrow() 例外を投げる
 */
public class GetTest {
    public static void main(String[] args) throws Exception {
        Optional<String> sample = Optional.empty();
        System.out.println(sample.orElseThrow(() -> new Exception()));
    }
}
