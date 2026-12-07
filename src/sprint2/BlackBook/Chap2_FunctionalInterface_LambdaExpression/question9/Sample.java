package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question9;

public class Sample {
    public static void main(String[] args) {
        Test test = new Test();

        // 下記はどちらもインスタンス生成処理をわたすだけ
        test.execute(() -> new C());
        // メソッド参照
        test.execute(C::new);
    }
}