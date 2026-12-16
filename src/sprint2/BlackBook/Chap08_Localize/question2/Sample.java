package sprint2.BlackBook.Chap08_Localize.question2;

import java.util.Locale;

/***
 * 
 * Java 19からの非推奨（deprecated）警告
 * 現在はファクトリメソッドの Locale.of()
 * 
 * 第一引数 言語コード 小文字
 * 第二引数 国コード 大文字
 * 
 * ※無効な値を渡してもコンパイルエラー/例外スローがない
 */
public class Sample {
    public static void main(String[] args) {
        Locale locale = new Locale("ja", "JA");
    }
}
