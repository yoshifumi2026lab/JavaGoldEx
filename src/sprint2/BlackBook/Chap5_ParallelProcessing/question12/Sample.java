package sprint2.BlackBook.Chap5_ParallelProcessing.question12;

/**
 * メモリ可視性（Memory Visibility）
 * 
 * volatile
 * 単にその変数だけを最新にする仕組みではなく、前後の処理の可視性・順序性にも関係
 * volatile の書き込みより前に行った処理は、読み取る側にも見えるようになる
 */
public class Sample {
    private static boolean ready = false;
    private static int number = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread reader = new Thread(() -> {
            while (!ready) {

            }
            System.out.println("number =" + number);
        });

        Thread writer = new Thread(() -> {
            number = 42;
            ready = true;
        });

        reader.start();
        writer.start();
    }
}
