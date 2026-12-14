package sprint2.BlackBook.Chap06_fileIO.question14;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 
 * - createDirectory()：親ディレクトリが存在しないと失敗する。
 * - createDirectories()：親ディレクトリが存在しなくても、まとめて作成できる。
 * resolve() は2つのパスを結合します
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        Path dir = Paths.get("fileIoSample", "que14");

        Path file = dir.resolve(Paths.get("data.txt"));
        Files.createFile(file);
    }
}
