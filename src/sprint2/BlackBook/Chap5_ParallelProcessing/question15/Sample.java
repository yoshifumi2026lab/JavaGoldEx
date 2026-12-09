package sprint2.BlackBook.Chap5_ParallelProcessing.question15;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 
 * newSingleThreadScheduledExecutor() 1つのスレッドでスケジュール実行
 * schedule() 指定時間後に1回実行
 * shutdown() 新しいタスクの受付を終了
 * isShutdown() shutdown状態か確認
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor();
        exec.schedule(() -> {
            System.out.println("finish");
            exec.shutdown();
        }, 1, TimeUnit.SECONDS);

        int count = 0;
        while (true) {
            Thread.sleep(100);
            if (exec.isShutdown()) {
                break;
            }
            System.out.println((++count) * 100 + "ms");
        }
    }
}
