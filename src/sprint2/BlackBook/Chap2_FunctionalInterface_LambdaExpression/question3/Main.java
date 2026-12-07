package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question3;

/**
 * 
 * 要点
 * 同じスコープ内にあるローカル変数と同じ名前にはできない。
 * 
 */
public class Main {
    public static void main(String[] args) {
        // String val = "A";
        String str = "A";
        Function f = (val) -> {
            System.out.println(val);
            System.out.println(str); // ラムダ式の中で外側の str を使うことはできる
        };

        f.test("B");
    }
}

// トップレベルのpublicクラス・インターフェースは、原則としてファイル名と一致させる。
interface Function {
    void test(String val);

}
