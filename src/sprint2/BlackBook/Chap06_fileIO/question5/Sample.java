package sprint2.BlackBook.Chap06_fileIO.question5;

import java.io.FileWriter;

/**
 * 
 * FileWriter
 * 第２引数
 * true 追記
 * false 上書き
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        FileWriter out = new FileWriter("output.txt", true);
        try (out) {
            out.write("\n");
            out.write("Hello, Java!");
        }
    }
}
