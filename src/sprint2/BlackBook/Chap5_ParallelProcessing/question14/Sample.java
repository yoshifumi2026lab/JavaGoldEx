package sprint2.BlackBook.Chap5_ParallelProcessing.question14;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 
 * newCachedThreadPool()
 * CachedThreadPoolは、アイドル状態のスレッドを60秒後に破棄
 * 
 * 最初
 * 35〜39
 * スレッド作成
 * 
 * 10秒後
 * 35〜39
 * 既存スレッドを再利用
 * 
 * 70秒後
 * 40〜44
 * 
 * スーパーインターフェース Execcutors
 * サブインターフェース Executor ExecutorService ExecutorSchedule
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        ExecutorService exec = Executors.newCachedThreadPool();
        Runnable test = () -> {
            System.out.println(Thread.currentThread().getId());
        };

        for (int i = 0; i < 5; i++) {
            exec.submit(test);
        }

        Thread.sleep(1 * 10000);
        System.out.println("----------10秒後----------");

        for (int i = 0; i < 5; i++) {
            exec.submit(test);
        }

        Thread.sleep(1 * 70000);
        System.out.println("----------70秒後----------");

        for (int i = 0; i < 5; i++) {
            exec.submit(test);
        }

    }
}
