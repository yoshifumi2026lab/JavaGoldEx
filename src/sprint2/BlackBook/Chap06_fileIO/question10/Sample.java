package sprint2.BlackBook.Chap06_fileIO.question10;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

/**
 * 
 * ① Itemオブジェクトを生成
 * 
 * new Item("apple", 100)
 * 
 * ② writeObject()
 * 
 * out.writeObject(item)
 * 
 * ③ オブジェクトをバイト列に変換
 * 
 * シリアライズ
 * 
 * ④ sample.ser に保存
 * 
 * Serializable は、簡単にいうと、
 * 
 * 「このクラスのオブジェクトはシリアライズしてもよいですよ」
 * とJavaに伝えるためのインターフェースです。
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        FileOutputStream fos = new FileOutputStream("sample.ser");

        ObjectOutputStream out = new ObjectOutputStream(fos);
        try (out) {
            Item item = new Item("apple", 100);
            out.writeObject(item);
        }
    }
}
