package sprint2.BlackBook.Chap06_fileIO.question6;

import java.io.BufferedWriter;
import java.io.FileWriter;

/**
 * 
 * flush() バッファの内容を書き出す。Writerは使い続けられる
 * close() 書き出してからWriterを閉じる。以降は使用できない
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        FileWriter out = new FileWriter("output.txt", true);
        BufferedWriter writer = new BufferedWriter(out);
        try (writer) {
            writer.newLine();
            writer.write("buffering output");
            writer.flush();
        }
    }
}
