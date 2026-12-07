package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question4;

/**
 * 
 * 要点
 * ラムダ式の外側であっても、ラムダ式から参照しているローカル変数は再代入できない
 * ラムダ式から参照する変数は、ラムダ式の定義時点で実質的にfinalである必要がある
 */
public class Sample {
    public static void main(String[] args) {
        int cnt = 0;
        Runnable r = () -> {
            // for (cnt = 0; cnt < 10; cnt++) {
            for (int i = 0; i < 10; i++) {
                System.out.println(i++);
            }
        };
        new Thread(r).start();
    }
}
