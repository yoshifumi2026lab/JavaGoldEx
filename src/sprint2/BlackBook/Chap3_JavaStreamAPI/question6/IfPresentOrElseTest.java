package sprint2.BlackBook.Chap3_JavaStreamAPI.question6;

import java.util.Optional;

/**
 * 
 * ifPresentOrElseメソッド
 * 第一引数 Consumer
 * 第二引数 Runnable（引数なし、戻り値なし）
 * 
 * 値があれば第一引数、なければ第二引数
 */
public class IfPresentOrElseTest {
    public static void main(String[] args) {
        Optional<String> samaple = Optional.empty();
        samaple.ifPresentOrElse(
                (str) -> System.out.println(str),
                () -> System.out.println("empty"));
    }

}
