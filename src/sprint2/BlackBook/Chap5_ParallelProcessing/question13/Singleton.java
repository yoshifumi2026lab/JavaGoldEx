
package sprint2.BlackBook.Chap5_ParallelProcessing.question13;

/**
 * 
 * Singletonにvolatileがついていない
 * 適切なメモリ可視性の保証がないと、別スレッドからは初期化が完了する前のインスタンスが見える
 * 
 * s.getValue()
 * 100 ではなく 0 が返る可能性
 * 
 * 1回目のチェック
 * instance == null ?
 * 
 * synchronized でロック取得
 * 
 * 2回目のチェック
 * instance == null ?
 * 
 * まだ null なら生成
 * instance = new Singleton();
 * 
 * 「1回目は無駄なロックを避けるため、2回目は重複生成を防ぐため
 */

public class Singleton {
    private static Singleton instance;

    private int value;

    private Singleton() {
        value = 100;
    }

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public int getValue() {
        return value;
    }
}