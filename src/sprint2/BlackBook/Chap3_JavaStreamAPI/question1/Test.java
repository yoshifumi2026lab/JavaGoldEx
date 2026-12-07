package sprint2.BlackBook.Chap3_JavaStreamAPI.question1;

import java.util.Optional;

/**
 * 
 * 要点
 * Optional（Java）
 * 
 * 値が存在する・存在しないを表現するクラス。
 * 
 * Optional.empty()：空のOptionalを生成。
 * 
 * Optional.of()：値を格納（null不可）。
 * 
 * Optional.ofNullable()：nullならemptyを返す。
 * 
 * isPresent()：値が存在するか確認。
 * 
 * isEmpty()：値が存在しないか確認。
 * 
 * get()：値を取得（空の場合はNoSuchElementException）。
 * 
 * orElse()：値がなければ代替値を返す。
 * 
 * メリット：値が存在しない可能性をメソッドの戻り値の型で明示できる。
 * 
 */
public class Test {
    public static void main(String[] args) {
        Optional<String> result = getFromArray(new String[] { "A", "B", "C", null }, 3);

        if (result.isEmpty()) {
            System.out.println("empty");
            return;
        }
        System.out.println(result.get());
    }

    private static <T> Optional<T> getFromArray(T[] array, int index) {
        if (array == null) {
            return Optional.empty();
        }
        try {
            return Optional.ofNullable(array[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            return Optional.empty();
        }

    }
}
