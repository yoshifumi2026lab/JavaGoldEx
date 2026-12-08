package sprint2.BlackBook.Chap5_ParallelProcessing.question2;

public class Sample {
    public static void main(String[] args) {

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("sub");
            }
        });
        t.start();

        Thread t2 = new Thread(() -> {
            System.out.println("sub2");
        });
        t2.start();

        System.out.println("main");
    }
}