package sprint2.BlackBook.Chap5_ParallelProcessing.question26;

import java.util.concurrent.Flow;
import java.util.concurrent.Flow.Subscriber;

/**
 * 
 * - request(n)：Subscriberが受信したいデータ数を要求する。
 * - onNext()：データを受け取る。
 * - cancel()：購読をキャンセルする。
 * - onComplete()：送信完了を通知する。
 * - onError()：エラーを通知する。
 */
class SampleSubscriber implements Subscriber<String> {
    private Flow.Subscription subscription;

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        this.subscription = subscription;
        System.out.println("onSubscribe: Subscriptionを受付ました。");
        subscription.request(3);
    }

    @Override
    public void onNext(String item) {
        System.out.println("onNext:" + item);
    }

    @Override
    public void onError(Throwable t) {
        t.printStackTrace();
    }

    @Override
    public void onComplete() {
        System.out.println("onComplete:完了！");
    }
}

public class Sample {
    public static void main(String[] args) {
        Flow.Publisher<String> p = (s) -> {
            // 無名クラスとしてFlow.Subscriptionを定義してインスタン化
            s.onSubscribe(new Flow.Subscription() {
                @Override
                public void request(long n) {
                    for (long i = 1; i <= n; i++) {
                        s.onNext("データ" + i);
                    }
                    s.onComplete();
                }

                @Override
                public void cancel() {
                    System.out.println("キャンセルされました");
                }
            });
        };
        p.subscribe(new SampleSubscriber());
    }
}
