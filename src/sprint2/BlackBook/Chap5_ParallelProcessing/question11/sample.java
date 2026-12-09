package sprint2.BlackBook.Chap5_ParallelProcessing.question11;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 
 * 時間の流れ（T1が先に取得した場合）
 * T1
 * ロック取得
 * 
 * ロック取得成功
 * 
 * Thread.sleep(200)
 * 
 * T2
 * 取得失敗
 * 
 * 100マイクロ秒以内に取得できない
 * 
 * false が返る
 * 
 * T1
 * 200ミリ秒後に処理終了
 * 
 * finally で unlock()
 */
public class sample {
    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> doWork("T1"));
        Thread t2 = new Thread(() -> doWork("T2"));

        t1.start();
        t2.start();

    }

    static void doWork(String name) {
        try {
            if (lock.tryLock(100, TimeUnit.MICROSECONDS)) {
                try {
                    System.out.println(name + "got the lock");
                    Thread.sleep(200);
                    System.out.print(name + "finished work");
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println(name + "could not get the lock");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
