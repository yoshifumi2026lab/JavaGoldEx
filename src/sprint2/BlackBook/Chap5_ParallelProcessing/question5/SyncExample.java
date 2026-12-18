
package sprint2.BlackBook.Chap5_ParallelProcessing.question5;

public class SyncExample {

    private final Object lock = new Object();

    // thisをロックする (自分自身をロック)
    public void example1() {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName()
                    + " thisのロック取得");

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println(Thread.currentThread().getName()
                    + " thisのロック解放");
        }
    }

    // lockオブジェクトをロックする
    public void example2() {
        synchronized (lock) {
            System.out.println(Thread.currentThread().getName()
                    + " lockのロック取得");

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println(Thread.currentThread().getName()
                    + " lockのロック解放");
        }
    }

    public static void main(String[] args) {
        SyncExample obj = new SyncExample();

        Thread t1 = new Thread(() -> obj.example1(), "スレッドA");
        Thread t2 = new Thread(() -> obj.example1(), "スレッドB");

        t1.start();
        t2.start();
    }
}
