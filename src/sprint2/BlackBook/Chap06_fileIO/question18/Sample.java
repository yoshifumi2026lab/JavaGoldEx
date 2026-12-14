package sprint2.BlackBook.Chap06_fileIO.question18;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

/**
 * 
 * 指定したディレクトリ以下を訪問していくメソッド
 * Files.walk() と似ているが、訪問時の処理を自分で定義
 * 
 * CONTINUE 訪問を続ける
 * TERMINATE ファイルツリーの訪問を終了
 * SKIP_SUBTREE 現在のディレクトリ配下をスキップ
 * SKIP_SIBLINGS 現在のファイル・ディレクトリの兄弟をスキップ
 * 
 * 
 * - walkFileTree()：ディレクトリ配下を順番に走査する
 * - SimpleFileVisitor：走査中に実行する処理を定義する
 * - visitFile()：ファイルを訪問したときに呼び出されるメソッド
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        Path dir = Paths.get("fileIoSample", "data");
        if (Files.exists(dir) == false) {
            Files.createDirectories(dir);
        }

        Files.createFile(dir.resolve(Paths.get("a.txt")));
        Files.createFile(dir.resolve(Paths.get("b.txt")));
        Files.createFile(dir.resolve(Paths.get("c.txt")));

        Files.list(dir).forEach(System.out::println);

        Files.walkFileTree(dir, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult visitFile(
                    Path file,
                    BasicFileAttributes attrs) throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }
        });
        Files.delete(dir);
        System.out.println("deleted");
    }
}
