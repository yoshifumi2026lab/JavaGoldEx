package sprint2.BlackBook.Chap5_ParallelProcessing.question3;

/**
 * 
 * レースコンディション 結果が不安定になる
 * 片方のスレッドの更新結果がもう片方によって上書きされてしまう
 */
public class Sample {
    public static void main(String[] args) {
        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                c.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                c.increment();
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(c.get());
    }

}
