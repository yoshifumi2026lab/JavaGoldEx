package sprint2.BlackBook.Chap5_ParallelProcessing.question6;

/**
 * 
 * ① Aがロックを取得
 * 
 * - count = 10 を読み取る
 * 
 * ② Aがcountを100に変更
 * 
 * - count = 100
 * 
 * ③ Bが同じロックを取得しようとする
 * - Aがロック中なので待機
 * - Bはまだロック内の処理を実行できない
 * 
 * ④ Aがロックを解放
 * 
 * - Aの変更が公開される
 * 
 * ⑤ Bがロックを取得
 * - Aの変更が見える
 * - count = 100
 * 
 * ロック取得時には、先行する同じロックの解放によって公開された変更が見えるように保証される
 * 
 * 同期関係がないデータ参照には保証がない、
 * 2つのスレッド間で、メモリの変更内容が正しく伝わることをJavaが保証する関係
 */
public class Main {
    static int count = 10;
    static final Object lock = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                count = 100;
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                count = 100;
            }
        });

        t1.start();
        t2.start();
    }
}
