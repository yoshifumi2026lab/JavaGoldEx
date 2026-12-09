package sprint2.BlackBook.Chap5_ParallelProcessing.question13;

public class Main {
    public static void main(String[] args) {
        Runnable task = () -> {
            Singleton s = Singleton.getInstance();
            if (s.getValue() != 100) {
                System.out.println("Uninitialiced: " + s.getValue());
            }

        };
        for (int i = 0; i < 10; i++) {
            new Thread(task).start();

        }
    }
}
