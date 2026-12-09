package sprint2.BlackBook.Chap5_ParallelProcessing.question17;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 
 * Rateは開始基準、Delayは終了基準
 * - メインスレッド：> を表示
 * - スケジュール実行スレッド：数字と interrupt を表示
 * 
 * scheduleWithFixedDelay
 * 処理が終わってから、指定した時間だけ待って次の処理を開始する
 */
public class Sample2 {
    public static void main(String[] args) throws Exception {
        ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor();

        exec.scheduleWithFixedDelay(() -> {
            int r = new Random().nextInt(10);
            System.out.print(r);
            try {
                Thread.sleep(r * 100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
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
