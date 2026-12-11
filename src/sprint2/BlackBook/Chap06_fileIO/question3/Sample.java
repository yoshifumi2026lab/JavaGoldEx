package sprint2.BlackBook.Chap06_fileIO.question3;

import java.io.FileReader;

/**
 * 
 * 文字入力ストリームを扱う
 * java.io.Readerのサブクラス → java.io.FileReaderクラスを使用
 * 
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        FileReader reader = null;

        try {
            reader = new FileReader("Sample.txt");
            int i = 0;
            while ((i = reader.read()) != -1) {
                char c = (char) i;
                System.out.print(c);
            }
        } finally {
            if (reader != null) {
                reader.close();
            }
        }

        // try-with-resourcesを使用すると自動でcloseが呼び出される
        // try-with-resourcesで既存変数を指定する場合、その変数は final または effectively final（実質的final）
        // である必要がある。
        // FileReader reader2 = null;
        System.out.println("-----try-with-resources-----");
        FileReader reader2 = new FileReader("Sample.txt");
        try (reader2) {
            int i = 0;
            while ((i = reader2.read()) != -1) {
                char c = (char) i;
                System.out.print(c);
            }
        }
    }
}
