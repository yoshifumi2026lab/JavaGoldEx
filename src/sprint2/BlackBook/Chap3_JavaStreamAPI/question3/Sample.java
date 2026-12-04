package sprint2.BlackBook.Chap3_JavaStreamAPI.question3;

import java.util.Optional;

/**
 * 
 * orElse 空であれば引数で渡した代替値
 */
public class Sample {
    public static void main(String[] args) {
        Optional<String> sample = Optional.of("A");
        System.out.println(sample.orElse("B"));
    }
}
