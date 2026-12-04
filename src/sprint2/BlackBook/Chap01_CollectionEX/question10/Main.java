package sprint2.BlackBook.Chap01_CollectionEX.question10;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/*
*   要点
*   Collection：コレクションの基本機能を定義するインターフェース(ListもSetもCollectionを継承)
*   List：サブインターフェース
*   ArrayList：Listを実装したクラス
*   
*   内部的に双方向リンク構造を使用するのは？ LinkedList
*   基本的なメソッドが同期化されているのは？ Vector
*   インデックスによる要素取得が得意なのは？ ArrayList
*
 */
public class Main {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        Collection<String> collection = list;
    }
}
