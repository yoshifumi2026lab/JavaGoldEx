package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question9;

import java.util.function.Supplier;

public class Test {
    public void execute(Supplier<A> supplier) {
        System.out.println("お決まりの事前処理");
        A a = supplier.get();
        a.Hello();
        System.out.println("お決まりの事後処理");
    }
}
