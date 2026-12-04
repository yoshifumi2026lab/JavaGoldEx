package sprint2.BlackBook.Chap01_CollectionEX.question12;

import java.util.ArrayDeque;
import java.util.Deque;

/*
*   要点
*   「Deque」「double ended queue」(両端キュー)の省略
*
*/
public class Sample {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        // 末尾からA,Bの順でキュー
        deque.addLast("A");
        deque.addLast("B");
        // 先頭からC,Dの順でキュー
        deque.addFirst("C");
        deque.addFirst("D");

        System.out.println(deque.removeFirst()); // D
        System.out.println(deque.removeLast()); // B

        // Dequeはキューだけでなく、スタック（LIFO）としても使える。
        Deque<String> stack = new ArrayDeque<>();

        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println(stack.pop()); // C
        System.out.println(stack.pop()); // B
        System.out.println(stack.pop()); // A
    }
}
