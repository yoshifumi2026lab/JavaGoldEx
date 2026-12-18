package sprint2.BlackBook.Chap5_ParallelProcessing.question19;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * - Executors：スレッドを生成するためのクラス
 * - newSingleThreadExecutor()：単一スレッドのExecutorServiceを生成
 * - ExecutorService：タスクの実行を管理するインターフェース
 * 
 * タスク内で例外発生 ExecutionException
 * キャンセル CancellationException
 * 待機中のスレッドが割り込み InterruptedException
 * 
 * Future.get() タスクが終了するまで呼び出し元のスレッドが待機
 */
public class Sample {
    public static void main(String[] args) throws Exception {
        ExecutorService exec = Executors.newSingleThreadExecutor();
        Future future = exec.submit(() -> {
            try {
                System.out.println("start");
                Thread.sleep(200);
                System.out.println("end");
            } catch (InterruptedException e) {
                throw new RuntimeException();
            }
        });

        if (future.get() == null) {
            System.out.println("finish");
        }
    }
}
