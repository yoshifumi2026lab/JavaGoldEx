package sprint2.BlackBook.Chap5_ParallelProcessing.question7;

/**
 * 
 * 再入可能性
 * モニターがロックカウントを記録している
 * 
 * 1. outer() 呼び出し
 * synchronized によりオブジェクトのロックを取得。
 *
 * ロックカウント：1
 * 
 * 2. inner() 呼び出し
 * 同じオブジェクトのロックを取得しようとする。
 * すでに自分が取得しているため、再取得できる。
 * ロックカウント：2
 * 
 * 3. inner() 終了
 * inner() のロックを解放。
 * ロックカウント：1
 * 
 * 4. outer() 終了
 * outer() のロックを解放。
 * ロックカウント：0
 */
public class ReentrantExample {
    public synchronized void outer() {
        System.out.print("outer start");
        inner(); // synchronizedメソッド呼び出し
        System.out.println("outer end");
    }

    public synchronized void inner() {
        System.out.println("inner");
    }
}
