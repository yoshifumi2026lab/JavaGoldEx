package sprint2.BlackBook.Chap08_Localize.question8;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import java.time.format.FormatStyle;

import java.util.Locale;

/**
 * BASIC_ISO_DATE 20261216
 * ISO_LOCAL_DATE 2026-12-16
 * ISO_LOCAL_TIME 11:46:00.5775851
 */
public class Sample {
    public static void main(String[] args) {
        DateTimeFormatter basicIsoFormat = DateTimeFormatter.BASIC_ISO_DATE;
        System.out.println(basicIsoFormat.format(LocalDate.now()));

        DateTimeFormatter isoLocalFormat = DateTimeFormatter.ISO_LOCAL_DATE;
        System.out.println(isoLocalFormat.format(LocalDate.now()));

        DateTimeFormatter isoLocalTimeFormat = DateTimeFormatter.ISO_LOCAL_TIME;
        System.out.println(isoLocalTimeFormat.format(LocalTime.now()));

        DateTimeFormatter isoFormat = DateTimeFormatter.ofPattern("yyyy年MM月dd日");
        System.out.println(isoFormat.format(LocalDate.now()));

        Locale.setDefault(Locale.US);
        // ロケール（地域・言語）に応じた日付形式を取得するメソッド
        DateTimeFormatter a = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL);

        DateTimeFormatter b = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG);

        DateTimeFormatter c = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);

        DateTimeFormatter d = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT);

        LocalDate date = LocalDate.now();

        System.out.println(a.format(date));
        System.out.println(b.format(date));
        System.out.println(c.format(date));
        System.out.println(d.format(date));

    }
}
