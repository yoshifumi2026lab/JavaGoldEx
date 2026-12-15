package sprint2.BlackBook.Chap06_fileIO.question15;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Sample {
    public static void main(String[] args) throws Exception {
        Path sample = Paths.get("fileIoSample", "sample.txt");
        if (Files.exists(sample) == false) {
            Files.createFile(sample);
        }

        // コピー先ディレクトリを作成
        Path idDir = Paths.get("fileIoSample", "id");
        Files.createDirectories(idDir);

        Path outFile = idDir.resolve("sample.bk_txt");
        Files.copy(sample, outFile);

        // 移動先ディレクトリを作成
        Path dir = Paths.get("fileIoSample", "subdir");
        Files.createDirectories(dir);

        Path dest = dir.resolve(Paths.get("sample.txt"));
        Files.move(sample, dest);
    }
}
