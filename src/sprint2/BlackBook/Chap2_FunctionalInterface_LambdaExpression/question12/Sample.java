package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question12;

public class Sample {
    public static void main(String[] args) {
        Item item = new Item.Builder(100).with(b -> {
            b.name = "orange";
            b.price = 120;
        }).build();

        System.out.println(item);
    }
}
