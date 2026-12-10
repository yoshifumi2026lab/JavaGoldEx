package sprint2.BlackBook.Chap06_fileIO.question1;

import java.io.File;

/**
 * java.io.Fil ディレクトリやファイルへパスを表すクラス
 * 
 * createNewFile() 新しいファイルを作成
 * mkdir() 空のディレクトリを作成
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        File file = new File("data.txt");
        if (file.exists() == false) {
            file.createNewFile();
        }
        System.out.println(file.getAbsolutePath());
    }
}
