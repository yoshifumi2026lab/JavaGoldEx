package sprint2.BlackBook.Chap06_fileIO.question4;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

/**
 * 
 * 文字データ（テキスト）
 * 
 * FileReader
 * ファイルから文字を読み込む
 * 組み合わせる
 * BufferedReader
 * バッファで効率化・readLine()も使える
 * 
 * バイナリデータ（画像・PDFなど）
 * 
 * FileInputStream
 * ファイルからバイトを読み込む
 * 組み合わせる
 * BufferedInputStream
 * バッファで効率化
 * 
 */
public class Sample2 {
    public static void main(String[] args) throws Exception {

        FileInputStream fis = new FileInputStream("photo.jpg");
        BufferedInputStream bis = new BufferedInputStream(fis);

        try (bis) {
            int data;

            while ((data = bis.read()) != -1) {
                System.out.println(data);
            }
        }
    }
}