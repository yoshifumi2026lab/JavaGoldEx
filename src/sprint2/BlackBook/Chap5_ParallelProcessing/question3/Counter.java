package sprint2.BlackBook.Chap5_ParallelProcessing.question3;

/**
 * 
 * synchronized
 * 同時実行を制御する仕組み 排他制御
 */
public class Counter {
    private int count = 0;

    public synchronized void increment() {
        count = count + 1;
    }

    public int get() {
        return count;
    }
}
