package sprint2.BlackBook.Chap3_JavaStreamAPI.question2;

import java.util.Optional;

/**
 * 
 * 要点
 * NoSuchElementException そのような要素 がみつからない
 */
public class getTest {
    public static void main(String[] args) {
        Optional<String> sample = Optional.empty();
        if (sample.isPresent()) {
            System.out.println(sample.get());
        }

    }
}
