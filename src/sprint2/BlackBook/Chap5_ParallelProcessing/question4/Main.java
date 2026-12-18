package sprint2.BlackBook.Chap5_ParallelProcessing.question4;

/**
 * 同じ Counter c を共有しているため、同じロックを取り合います。
 * - t1がロックを取得 → increment() を実行
 * - t2はロック解除まで待機
 * - t1が終了 → ロック解放
 * - t2がロックを取得 → increment() を実行
 */
public class Main {
    public static void main(String[] args) {
        Counter c = new Counter();
        Thread t1 = new Thread(() -> c.increment());
        Thread t2 = new Thread(() -> c.increment());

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
