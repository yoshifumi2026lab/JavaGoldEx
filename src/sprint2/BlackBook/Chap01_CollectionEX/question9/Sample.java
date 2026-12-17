package sprint2.BlackBook.Chap01_CollectionEX.question9;

/*
*   要点
*   ポリモーフィズムは、親クラスの参照で子クラスのインスタンスを扱える仕組み。
*   宣言	意味
*   Test<B>	型引数はBに固定
*   Test<? super B>	BまたはBの親クラスを許容
*   Test<? extends B>	BまたはBの子クラスを許容
*
*   B b = new C();  CのインスタンスをB型の変数で受け取っている。 実際のインスタンスがCだからCへダウンキャストできる
*   B b = new B();  C c = (C) b; // 実行時エラー実際に生成したインスタンスは new B()
*   ※子クラスへキャストする時は実際のインスタンスがその子クラスである必要がある
 */
public class Sample {
    public static void main(String[] args) {
        Test<? super B> a = new Test<A>(new A());
        Test<? super B> b = new Test<B>(new B());

        // 型パラメータにはBもしくはより上位しか使えないのでコンパイルエラー
        // Test<? super B> c = new Test<C>(new C());

        // AはBのサブクラスではないのでコンパイルエラー
        // a.setValue(new A());
        a.setValue(new B());
        a.setValue(new C());

        // 取り出す時には何型が入っているかが不定のためObject型になる
        Object objA = a.getValue();
        Object objB = b.getValue();

        // 任意の型で扱う場合にはキャスト式が必要(ただし安全ではない)
        A aObj = (A) a.getValue();
        B bObj = (B) b.getValue();

        A xObj = (A) b.getValue(); // 実際のインスタンスがBなら、Bの親であるAにはキャスト
        C cObj = (C) b.getValue(); // 子であるCへのキャストは保証されない

    }

}
