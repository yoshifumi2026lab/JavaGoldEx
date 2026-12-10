package sprint2.BlackBook.Chap5_ParallelProcessing.question23;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 
 * 5つのスレッドの動き
 * Thread 1
 * START → sleep → END → await()
 * 
 * Thread 2
 * START → sleep → END → await()
 * 
 * Thread 3
 * START → sleep → END → await()
 * 
 * Thread 4
 * START → sleep → END → await()
 * 
 * Thread 5
 * START → sleep → END → await()
 * 
 * 5つ全員が await() に到着
 * 
 * Barrier Action
 * it's all done.
 * 
 * その後、待機していた5つのスレッドが先へ進める
 */
public class Sample {
    public static void main(String[] args) {
        ExecutorService exec = Executors.newFixedThreadPool(5);

        CyclicBarrier barrier = new CyclicBarrier(5, () -> {
            System.out.println("it's all done.");
        });

        for (int i = 0; i < 5; i++) {
            exec.submit(new Task(barrier));
        }
    }
}
