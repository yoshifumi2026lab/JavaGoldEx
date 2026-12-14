package sprint2.BlackBook.Chap06_fileIO.question17;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.BiPredicate;

/**
 * 
 * Files.list 下の階層までは検索しません
 * Files.walk() 指定したディレクトリ以下を再帰的に取得
 * Files.find()：条件を指定して検索
 * 
 * base 検索開始位置
 * 3 最大検索階層
 * bp 検索条件
 * 
 * BasicFileAttributes
 * 属性
 * 
 * ファイルがどんな状態・情報を持っているか。
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        Path base = Paths.get(".");
        Files.list(base).forEach(System.out::println);

        System.out.println("---");
        Files.walk(base.resolve("src"))
                .forEach(System.out::println);

        System.out.println("---");
        BiPredicate<Path, BasicFileAttributes> bp = (p, str) -> {
            return p.toFile().getName().endsWith(".jpg");
        };

        Files.find(base, 3, bp).forEach(System.out::println);
    }
}
