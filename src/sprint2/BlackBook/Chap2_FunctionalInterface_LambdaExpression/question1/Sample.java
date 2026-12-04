package sprint2.BlackBook.Chap2_FunctionalInterface_LambdaExpression.question1;

public class Sample {
    public static void main(String[] args) {
        Runnable r = () -> {
            System.out.println("hello");
        };
        Thread thread = new Thread(r);
        thread.start();

        try {
            // 新しいスレッドの終了を待つ
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("finish!");
    }
}
