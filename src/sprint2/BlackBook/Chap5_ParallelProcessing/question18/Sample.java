package sprint2.BlackBook.Chap5_ParallelProcessing.question18;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 
 * - Executors：スレッドプールを作る側
 * - ScheduledExecutorService：定期実行を管理する側
 * 
 * - 左側：インターフェース（型）
 * - 右側：Executorsクラスのstaticメソッド（生成処理）
 * - 戻り値：ScheduledExecutorService型
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        ScheduledExecutorService exec = Executors.newScheduledThreadPool(2);
        exec.scheduleWithFixedDelay(() -> {
            System.out.println("A");
        }, 1, 1, TimeUnit.SECONDS);

        exec.scheduleWithFixedDelay(() -> {
            System.out.println("B");
        }, 1, 1, TimeUnit.SECONDS);

        Thread.sleep(10000);
        exec.shutdown();
    }
}
