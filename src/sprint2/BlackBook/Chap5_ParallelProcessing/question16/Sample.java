package sprint2.BlackBook.Chap5_ParallelProcessing.question16;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 
 * schedule() 指定時間後に1回だけ実行
 * scheduleAtFixedRate() 一定間隔で繰り返す
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor();

        exec.scheduleAtFixedRate(() -> {
            System.out.println("interrupt");
        }, 1, 1, TimeUnit.SECONDS);

        int count = 0;
        while (true) {
            Thread.sleep(100);
            System.out.print(">");
            count++;
            if (count == 100) {
                exec.shutdown();
                break;
            }
        }
    }
}
