package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question8;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Supplier<List<String>> supplier = () -> new ArrayList();
        List<String> list = supplier.get();
    }
}
