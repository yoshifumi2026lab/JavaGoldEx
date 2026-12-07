package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question2;

/**
 * 要点
 * 処理１つの場合は{}省略可 return不要
 * 引数１の場合は()省略可能
 * 複数処理の場合は{}必要
 * 戻り値ありの場合はreturn必要
 */
public class Main {
    public static void main(String[] args) {
        Function f = (name) -> {
            return "hello," + name;
        };

        Function f2 = (name) -> "hello," + name;

        Function f3 = name -> {
            return "hello," + name;
        };

    }

    private static interface Function {
        String test(String name);
    }
}