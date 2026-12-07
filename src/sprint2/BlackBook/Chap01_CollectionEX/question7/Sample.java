package sprint2.BlackBook.Chap01_CollectionEX.question7;

/*
*   要点
*   メソッドの戻り値はObjectになる
*   メソッドの引数にはnullリテラルしか渡せない
*/
public class Sample {
    public static void main(String[] args) {
        Test<?> test = new Test<>("Hello");
        String msg = (String) test.getValue(); // ダウンキャストが必要

        // test.setValue("sample"); 非境界ワイルドカードによってフィールドの型が不定であるため コンパイルエラー
        // test.setValue(new Object()); 上記と同様 コンパイルエラー
        test.setValue(null); // 唯一代入できるのがnullリテラルのみ
    }

}
