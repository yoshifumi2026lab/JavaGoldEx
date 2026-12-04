package sprint2.BlackBook.Chap01_CollectionEX.question11;

import java.util.ArrayDeque;
import java.util.Queue;

/*
*  要点
*  FIFO（先入れ先出し）
*　最初に格納した要素を最初に取り出す
*/
public class Sample {
    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();
        queue.add("A");
        queue.add("B");
        queue.add("C");
        queue.add("D");
        queue.add("E");

        queue.stream().forEach(System.out::println);

    }
}
