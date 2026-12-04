package sprint2.BlackBook.Chap01_CollectionEX.question8;

/*
*   要点
*   上限境界ワイルドカードでもnullリテラルしか渡せない
*   理由　Testフィールドには、<B>もしくは<C>のインスタンスを持っているかもしれないから
*/
public class Sample {
    public static void main(String[] args) {
        Test<? extends B> test = new Test<B>(new B());
        B b = test.getValue();
        b.hello();

        // test.setValue(new B()); コンパイルエラー

        Test<? extends B> test2 = new Test<C>(new C());
        B b2 = test2.getValue();
        b2.hello();

        // Test<? extends B> test3 = new Test<A>(new A()); コンパイルエラー

    }

}
