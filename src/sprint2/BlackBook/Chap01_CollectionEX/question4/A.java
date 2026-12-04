package sprint2.BlackBook.Chap01_CollectionEX.question4;

/**
 * 【コンストラクタと継承の要点】
 *
 * ・コンストラクタを1つも定義していない場合、
 * コンパイラによってデフォルトコンストラクタが自動生成される。
 *
 * ・コンストラクタの先頭にthis()やsuper()を明示しない場合、
 * 暗黙的にsuper()が挿入される。
 *
 * ・super()は親クラスの引数なしコンストラクタを呼び出す。
 *
 * ・親クラスにアクセス可能な引数なしコンストラクタがない場合、
 * super(引数)を明示的に指定する必要がある。
 *
 * ・子クラスのコンストラクタの引数の有無と、
 * 親クラスのコンストラクタの引数の有無は連動しない。
 */
public class A {
    private String value = "Hello A";

    public A() {
        System.out.println("constructor A");
    }

    public A(String value) {
        System.out.println("With arguments constructor" + value);
    }

    public String getValue() {
        return value;
    }
}
