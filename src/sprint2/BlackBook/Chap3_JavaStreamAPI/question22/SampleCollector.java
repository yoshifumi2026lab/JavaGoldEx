package sprint2.BlackBook.Chap3_JavaStreamAPI.question22;

import java.util.EnumSet;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/**
 * 
 * accumulator：要素を追加するときのカンマ
 * combiner：分割された結果を結合するときのカンマ
 */
public class SampleCollector implements Collector<String, StringBuilder, String> {
    @Override
    public Supplier<StringBuilder> supplier() {
        return StringBuilder::new;
    }

    // 1つの要素を追加するとき
    @Override
    public BiConsumer<StringBuilder, String> accumulator() {
        return (builder, str) -> {
            if (builder.length() != 0) {
                builder.append(",");
            }
            builder.append(str);
        };
    }

    // 別々に作られた2つのStringBuilderを結合する処理。
    @Override
    public BinaryOperator<StringBuilder> combiner() {
        return (a, b) -> {
            if (a.length() != 0) {
                a.append(",");
            }
            a.append(b);
            return a;

        };
    }

    @Override
    public Function<StringBuilder, String> finisher() {
        return builder -> builder.toString();
    }

    @Override
    public Set<Characteristics> characteristics() {
        return EnumSet.noneOf(Characteristics.class);
    }

}
