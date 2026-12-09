package sprint2.BlackBook.Chap5_ParallelProcessing.question10;

public class Sample {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread A = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread A: lock1を取得");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
                synchronized (lock2) {
                    System.out.println("Thread A: lock2を取得");
                }
            }
        });

        Thread B = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread B: lock2を取得");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
                synchronized (lock1) {
                    System.out.println("Thread A: lock1を取得");
                }
            }
        });

        A.start();
        B.start();
    }
}
