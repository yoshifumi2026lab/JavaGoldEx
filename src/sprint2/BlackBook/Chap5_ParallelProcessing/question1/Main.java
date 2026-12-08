package sprint2.BlackBook.Chap5_ParallelProcessing.question1;

/**
 * 【start() と run() の違い】
 *
 * start()：新しいスレッドを開始し、そのスレッドでrun()を実行する。
 * run() ：直接呼び出すと、新しいスレッドは作成されない。
 *
 * 【今回のポイント】
 * 今回は t.run() を直接呼び出しているため、
 * start() は実行されず、mainスレッドでrun()が実行される。
 *
 * そのため、出力は B のみ。
 *
 * 【start()を呼び出した場合】
 * オーバーライドしたstart()が実行される。
 * super.start()で親Threadのstart()を呼び出すと、
 * 新しいスレッドが開始される。
 *
 * 匿名クラスでrun()をオーバーライドしているため、
 * 新しいスレッドでは子のrun()が実行され、Bが出力される。
 *
 * start()側ではsuper.start()の後にAを出力する。
 * ただし、AとBの出力順序は保証されない。
 */
public class Main {
    public static void main(String[] args) {
        Thread t = new Thread() {
            @Override
            public synchronized void start() {
                super.start();
                System.out.println("A");
            }

            @Override
            public void run() {
                super.run();
                System.out.println("B");
            };
        };
        t.run();
    };
}
