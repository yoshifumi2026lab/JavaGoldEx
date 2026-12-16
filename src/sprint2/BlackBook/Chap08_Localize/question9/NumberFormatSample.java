package sprint2.BlackBook.Chap08_Localize.question9;

import java.util.Locale;
import java.text.NumberFormat;

/**
 * 
 * 小数点以下は通貨の表示ルールに従って丸められる
 */
public class NumberFormatSample {
    public static void main(String[] args) {
        Locale.setDefault(Locale.JAPAN);
        NumberFormat a = NumberFormat.getInstance();
        NumberFormat b = NumberFormat.getIntegerInstance();
        NumberFormat c = NumberFormat.getCurrencyInstance();
        NumberFormat d = NumberFormat.getPercentInstance();

        System.out.println(a.format(1000.1));
        System.out.println(b.format(1000.1));
        System.out.println(c.format(1000.1));
        System.out.println(d.format(0.1));

        NumberFormat us = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println("US変更：" + us.format(1000.1));
    }
}
