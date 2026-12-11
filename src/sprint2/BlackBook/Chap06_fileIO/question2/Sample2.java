package sprint2.BlackBook.Chap06_fileIO.question2;

import java.io.File;
import java.io.FileFilter;

/**
 * listFiles()
 * オーバーロードされている
 * FileFilter型の引数を引数に受け取れる
 * 
 * 
 * listFiles() 全ファイル・ディレクトリを取得
 * listFiles(FileFilter) 条件に合うファイルを取得
 * accept(File pathname) true なら採用、false なら除外
 */
public class Sample2 {
    public static void main(String[] args) {
        File rootDir = new File(".");

        FileFilter filter = (path) -> {
            if (path.isDirectory()) {
                return true;
            }
            if (path.getName().endsWith(".java")) {
                return true;
            }
            return false;
        };

        showTree(rootDir, filter, "");
    }

    private static void showTree(File dir, FileFilter filter, String indent) {
        File[] files = dir.listFiles(filter);
        for (File file : files) {
            System.out.println(indent + file.getName());
            if (file.isDirectory()) {
                showTree(file, filter, indent + "");
            }
        }
    }
}
