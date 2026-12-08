package app;

import java.util.ServiceLoader;
import java.util.Iterator;

/**
 * 
 * loadメソッド classリテラル(クラスの定義情報を表すデータ)を渡す
 * 
 * ① Hello.java
 * 
 * サービスの仕様（インターフェース）
 * 
 * String hello();
 * 
 * 
 * ② HelloImpl.java
 * 
 * サービスの実装
 * 
 * implements Hello
 * 
 * 
 * ③ META-INF/services/app.Hello
 * 
 * 実装クラスの登録
 * 
 * lib.HelloImpl
 * 
 * 
 * ④ ServiceLoader
 * 
 * 登録情報を読み込んで実装を発見
 * 
 * ServiceLoader.load(Hello.class)
 * 
 * 
 * ① Hello.java SPI（サービスの仕様）
 * ② HelloImpl.java サービスプロバイダ（実装）
 * ③ META-INF/services プロバイダの登録情報
 * ④ ServiceLoader プロバイダを発見・読み込む仕組み
 * 
 * ClassLoader クラスファイルを読み込む
 * ServiceLoader SPIのプロバイダを発見・ロードする
 */
public class Sample {
    public static void main(String[] args) {
        Iterator<Hello> hellos = ServiceLoader.load(Hello.class).iterator();

        if (!hellos.hasNext()) {
            System.out.println("実装クラスが見つかりません");
            return;
        }

        while (hellos.hasNext()) {
            Hello h = hellos.next();
            System.out.println(h.hello());
        }
    }
}
