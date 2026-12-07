package sprint2.BlackBook.Chap4_JavaModuleSystem.question6.src.lib.com.example;

/**
 * 
 * JARファイルからモジュール名を自動的に決める
 * module-info.class がないJARをモジュールパスに置く。
 * 
 * モジュール名を持たない
 * クラスパスに配置したクラスは無名モジュールに属する。
 * 
 * 自動モジュール
 * すべての名前付きモジュールを読み取れる。
 * クラスパス上のクラス（無名モジュール）も読み取れる。
 * 
 * 
 * 無名モジュールには名前がないためmodule-info.classでrequiresで宣言できない
 * 
 * 自動/無名から名前付きモジュール参照する場合 --add-modukesオプションが必要
 */
public class Tool {
    public static void main(String[] args) {
        System.out.println("自動モジュール");
    }
}
