package sprint2.BlackBook.Chap08_Localize.question5;

import java.util.Locale;

/**
 * 
 * IETE言語タグそのものを組み込んだファクトリメソッド
 * 
 */
public class Sample {
    public static void main(String[] args) {
        Locale locale = Locale.forLanguageTag("en-US-x-lvariant-POSIX");

        System.out.println(locale);
        System.out.println(locale.getCountry());
        System.out.println(locale.getLanguage());

    }
}
