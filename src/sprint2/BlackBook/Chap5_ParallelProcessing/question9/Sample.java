package sprint2.BlackBook.Chap5_ParallelProcessing.question9;

public class Sample {
    public static void main(String[] args) {
        Object lock = new Object();// モニター対象のオブジェクト

        Thread A = new Thread(() -> {
            synchronized (lock) {
                System.out.println("1: start");
                try {
                    System.out.println("2: A is waiting...");
                    lock.wait();
                } catch (InterruptedException e) {
                }
                System.out.println("5: A resumed");
            }
        });
        Thread B = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
            synchronized (lock) {
                System.out.println("3: B start");
                System.out.println("4: B notify");
                lock.notify();
            }
        });

        A.start();
        B.start();

    }
}
