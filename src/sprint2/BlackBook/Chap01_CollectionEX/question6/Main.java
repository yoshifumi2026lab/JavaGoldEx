package sprint2.BlackBook.Chap01_CollectionEX.question6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/*
* 　要点
*   ・中身の型は分からないけど、何らかの型を持ったListなら受け取れる
*   ・List<Object> はObject型のListを意味するけど、List<?> は型を限定せずに受け取れる。
*   ・非境界ワイルドカード　（ワイルドカードに制限を設けることができる）
*
*  T extends Number と ? extends Number
*  `T`：型パラメータ。呼び出し時に具体的な型が決まり、型を引数・戻り値などで再利用できる。
*  `?`：ワイルドカード。型を特定せず、条件に合う型を受け入れる。
*  `? extends Number`：Numberとその子型を持つジェネリクス型を受け入れる。取り出した値はNumberとして扱える。
*  `?` 単独が戻り値の型になるわけではない。`List<?>` のように使用する。
*  上限境界。読み取り向き（Read）
*/
public class Main {
    public static void main(String[] args) {
        // List<Object> a = new ArrayList<String>(); ※Object型のListを意味する
        List<?> list = new ArrayList<String>(); // List<?> は型を限定せずに受け取れる。
        Object obj = list.get(0); // ※get()で取り出した値は、コンパイル時には型が分からないためObjectとして扱う。だからObjectに代入できる。

        List<Integer> a = List.of(1, 2, 3, 4, 5);
        List<String> b = List.of("A", "B", "C");

        printAll(a);
        printAll(b);

    }

    private static void printAll(Collection<?> collection) {
        collection.stream()
                .forEach(System.out::println);
    }
}