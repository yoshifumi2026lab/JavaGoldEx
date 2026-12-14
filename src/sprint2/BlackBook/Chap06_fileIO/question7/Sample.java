package sprint2.BlackBook.Chap06_fileIO.question7;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * sample.jpg
 * 
 * コピー元ファイル
 * 
 * FileInputStream
 * 
 * バイトデータを読み込む
 * 
 * BufferedInputStream
 * 
 * バッファを利用して読み込む
 * 
 * byte[] data
 * 
 * 1024バイトずつ受け取る
 * 
 * BufferedOutputStream
 * 
 * バッファに書き込む
 * 
 * FileOutputStream
 * 
 * ファイルに書き込む
 * 
 * sample_bk.jpg
 * 
 * 
 * readNBytes(int len)
 * 任意のバイトバイト数を指定できる
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        FileInputStream fis = new FileInputStream("photo.jpg");
        BufferedInputStream bis = new BufferedInputStream(fis);

        FileOutputStream fos = new FileOutputStream("photo_bk.jpg");
        BufferedOutputStream bos = new BufferedOutputStream(fos);

        try (bis; bos) {
            byte[] data = null;
            while ((data = bis.readNBytes(1024)).length != 0) {
                bos.write(data);
            }
            bos.flush();
        }
    }
}
