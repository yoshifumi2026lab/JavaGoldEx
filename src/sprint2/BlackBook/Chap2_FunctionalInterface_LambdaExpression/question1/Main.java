package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question1;

/**
 * 要点
 * データ型を省略することができる
 * 関数型インターフェースとは、抽象メソッドを1つだけ持つインターフェース
 * ラムダ式を使うことで、その抽象メソッドの具体的な処理を記述できる
 */
public class Main {
    public static void main(String[] args) {
        Algorithm algorithm1 = (String name) -> {
            System.out.println("hello," + name);
        };
        Algorithm algorithm = (name) -> {
            System.out.println("hello," + name);
        };
        Service s = new Service();
        s.setLogic(algorithm);
        s.doProcess("Lambda");
    }
}
