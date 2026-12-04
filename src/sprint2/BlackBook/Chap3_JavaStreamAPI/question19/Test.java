package sprint2.BlackBook.Chap3_JavaStreamAPI.question19;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * 
 * 第一引数 int型 ： 初期値
 * 
 * 初期値なし → 結果がない可能性がある → Optional
 * 初期値あり → 必ず初期値以上の結果がある → T
 * reduce() のオーバーロードの型はInteger
 * 
 */
public class Test {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        Integer result1 = list.stream().reduce(10, (a, b) -> a + b);

        Optional<Integer> result2 = list.stream().reduce((a, b) -> a + b);

        System.out.println("reduce 引数１ ->" + result1);
        System.out.println("reduce 引数２ ->" + result2.get());
    }
}
