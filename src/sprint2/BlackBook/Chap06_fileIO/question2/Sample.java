package sprint2.BlackBook.Chap06_fileIO.question2;

import java.io.File;

/**
 * listFiles()
 * ディレクトリ内のファイルやディレクトリの一覧を取得する
 */
public class Sample {
    public static void main(String[] args) {
        File rootDir = new File(".");
        showTree(rootDir, "  ");
    }

    private static void showTree(File dir, String indent) {
        File[] files = dir.listFiles();
        for (File file : files) {
            System.out.println(indent + file.getName());
            if (file.isDirectory()) {
                showTree(file, indent + "");
            }
        }
    }
}
