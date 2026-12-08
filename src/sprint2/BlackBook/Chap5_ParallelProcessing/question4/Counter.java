package sprint2.BlackBook.Chap5_ParallelProcessing.question4;

/**
 * 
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
