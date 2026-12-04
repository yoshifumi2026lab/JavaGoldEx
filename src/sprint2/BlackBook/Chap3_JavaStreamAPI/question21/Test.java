package sprint2.BlackBook.Chap3_JavaStreamAPI.question21;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * 
 * 外部状態を直接変更せず、Streamの処理結果として値を取得する設計が推奨される。
 */
public class Test {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Consumer<String> c = str -> {
            list.add(str);
        };
        LazyExecute.execute(c);
        System.out.print(list.size());

        // 修正
        List<String> result = Arrays.asList("Hello")
                .stream()
                .collect(Collectors.toList());
        System.out.print(result.size());
    }
}
