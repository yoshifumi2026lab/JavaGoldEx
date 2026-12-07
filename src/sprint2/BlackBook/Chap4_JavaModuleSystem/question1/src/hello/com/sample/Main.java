package sprint2.BlackBook.Chap4_JavaModuleSystem.question1.src.hello.com.sample;

/**
 * 
 * Javaモジュールシステムのコンパイルコマンド
 * javac -d .\mods\hello\ .\src\hello\module-info.java
 * .\src\hello\com\sample\Main.java
 * 
 * javac ----> Javaコンパイラ
 * -d ----> コンパイル後の出力先を指定
 * .\mods\hello\ ----> .class ファイルの出力先
 * module-info.java ----> モジュール定義ファイル
 * Main.java ----> Javaのソースファイル
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
