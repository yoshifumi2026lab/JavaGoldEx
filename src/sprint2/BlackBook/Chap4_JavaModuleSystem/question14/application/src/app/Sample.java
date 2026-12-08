package app;

import java.util.ServiceLoader;
import java.util.Iterator;

/**
 * 
 * java --module-path ".\application\app.jar;.\library\lib.jar" -m
 * app/app.Sample
 * 
 * Windowsでは、複数のパスを指定するときに セミコロン ; で区切る
 * 今回のパスにスペースがなければ、引用符は必須ではない
 * 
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
