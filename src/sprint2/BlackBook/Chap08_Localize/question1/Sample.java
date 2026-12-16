package sprint2.BlackBook.Chap08_Localize.question1;

import java.util.Locale;

/**
 * getDefault()
 * 実行しているコンピュータのデフォルトのロケール情報を戻す
 * 
 * java "-Duser.language=en" "-Duser.country=US" -cp
 * ".\src\sprint2\BlackBook\Chap08_Localize\question1\out"
 * sprint2.BlackBook.Chap08_Localize.question1.Sample
 */
public class Sample {
    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        // 国を表示する
        System.out.println(locale.getCountry());
        // 言語を表示する
        System.out.println(locale.getLanguage());
    }
}
