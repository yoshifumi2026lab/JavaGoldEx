package sprint2.BlackBook.Chap5_ParallelProcessing.question8;

/**
 * 
 * join();
 * あるスレッドが別のスレッドの終了を待つためのメソッド
 */
public class Sample {
    public static void main(String[] args) throws InterruptedException {
        Thread woker = new Thread(() -> {
            System.out.println("1: worker start");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {

            }
            System.out.println("2: worker end");
        });

        woker.start();

        System.out.println("3:main before join");
        woker.join();
        System.out.println("4:main after join");
    }
}
