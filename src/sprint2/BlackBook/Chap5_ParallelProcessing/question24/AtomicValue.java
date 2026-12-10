package sprint2.BlackBook.Chap5_ParallelProcessing.question24;

import java.util.concurrent.atomic.AtomicInteger;;

/**
 * 
 * - AtomicInteger：スレッドセーフな整数
 * - addAndGet(n)：加算後の値を返す
 * - getAndAdd(n)：加算前の値を返す
 * - incrementAndGet()：1加算して結果を返す
 * - getAndIncrement()：加算前の値を返す
 */
public class AtomicValue extends Value {
    private AtomicInteger num = new AtomicInteger(0);

    public void add(int num) {
        this.num.addAndGet(num);
    }

    public int get() {
        return this.num.intValue();
    }
}
