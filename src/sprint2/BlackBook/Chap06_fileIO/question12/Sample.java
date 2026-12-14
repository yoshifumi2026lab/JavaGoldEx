package sprint2.BlackBook.Chap06_fileIO.question12;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 
 * - Path：インターフェース
 * - Paths.get() : staticメソッドを提供するユーティリティクラス
 * - Path.of()：staticメソッド（Java 11～）
 * - toPath()：File → Path
 * - toFile()：Path → File
 * - Files.exists()：存在確認
 * 
 */
public class Sample {
    public static void main(String[] args) {

        Path path = Paths.get("Sample.java");
        System.out.println("----------");
        System.out.println(Files.exists(path) + ": Sample.java {Paths.get()}");
        System.out.println(path);

        Path path2 = Paths.get("fileIoSample", "Sample.txt");
        System.out.println("----------");
        System.out.println(Files.exists(path2) + ": JavaGold\\Sample.txt");
        System.out.println(path2);

        System.out.println(path2.toAbsolutePath() + " : (絶対パス)");

        Path path3 = Paths.get("fileIoSample/Sample.txt");
        System.out.println("----------");
        System.out.println(Files.exists(path3) + ": JavaGold\\Sample.txt");
        System.out.println(path3);

        Path pathJava11 = Path.of("Sample.txt");
        System.out.println("----------");
        System.out.println(Files.exists(pathJava11) + ": Sample.txt {Paths.get()}");
        System.out.println(pathJava11);

        Path pathToPath = new File("Sample.txt").toPath();
        System.out.println("----------");
        System.out.println(Files.exists(pathToPath) + ": Sample.txt {new File(\"Sample.txt\").toPath()}");
        System.out.println(pathToPath);

        Path pathTofile = new File("Sample.txt").toPath();
        File file = pathTofile.toFile();
        System.out.println("----------");
        System.out.println(file + ": Sample.txt {new File(\"Sample.txt\").toPath()}");
        System.out.println(file);

    }
}
