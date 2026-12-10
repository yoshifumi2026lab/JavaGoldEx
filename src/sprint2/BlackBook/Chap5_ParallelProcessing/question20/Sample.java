package sprint2.BlackBook.Chap5_ParallelProcessing.question20;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * 
 * submit()
 * 正常終了時にnull以外を返したい場合は第２引数に指定
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        ExecutorService exec = Executors.newSingleThreadExecutor();
        Future<?> future = exec.submit(() -> {
            try {
                // throw new InterruptedException();
                Thread.sleep(1000);
                System.out.println("実行");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, 0);
        if (future.get() != null) {
            System.out.println("finish:" + future.get());
        }
    }

}
