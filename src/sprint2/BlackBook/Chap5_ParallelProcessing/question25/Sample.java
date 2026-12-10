package sprint2.BlackBook.Chap5_ParallelProcessing.question25;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 
 * CopyOnWriteArrayListは読み取り中に変更されても、読み取り側には変更が反映されない
 * 
 * こちらは5秒待った後に実行されます。
 * その時点では WriteTask による追加が完了しているため、10～19も表示される
 */
public class Sample {
    public static void main(String[] args) {
        List<Integer> list = new CopyOnWriteArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        ExecutorService exec = Executors.newFixedThreadPool(2);
        exec.submit(new WriteTask(list));
        exec.submit(new ReadTask(list));

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        exec.shutdown();

        System.out.println("---");
        list.forEach(System.out::println);
    }
}
