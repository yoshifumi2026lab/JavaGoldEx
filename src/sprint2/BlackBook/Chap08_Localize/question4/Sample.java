package sprint2.BlackBook.Chap08_Localize.question4;

import java.util.Locale;

/**
 * 
 * builderクラス
 * 内部クラスを囲んでいる外側のクラスをエンクロージングクラス
 * Locleのエンクロージングクラス名が必要
 */
public class Sample {
    public static void main(String[] args) {
        Locale locale = new Locale.Builder()
                .setLanguage("ja")
                .setRegion("JP")
                .setScript("Jpan")
                .build();

        // 国を表示する
        System.out.println(locale.getCountry());
        // 言語を表示する
        System.out.println(locale.getLanguage());

    }
}
