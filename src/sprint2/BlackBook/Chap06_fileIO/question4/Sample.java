package sprint2.BlackBook.Chap06_fileIO.question4;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * 
 * read() int 1文字
 * readLine() String 1行
 * 
 * - BufferedReader → 文字データ
 * - BufferedInputStream → バイナリデータ
 * - バッファ → 一時的にデータを蓄える領域
 * - バッファリング → まとめて読み込むことでアクセス回数を減らす
 * 
 * バッファ（メモリ）からのデータ取り出しは高速
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("sample.txt");
        BufferedReader reader = new BufferedReader(fr);

        try (reader) {
            String line = null;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
