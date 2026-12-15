package sprint2.BlackBook.Chap07_JDBC.question3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 
 * - Connection：JDBCが提供するインターフェース
 * - DriverManager：JDBCが提供するクラス
 * - NetConnection：Derbyドライバ側の実装クラス
 * 
 * コンパイル
 * javac -cp
 * ".;C:\Java\db-derby-10.17.1.0-bin\lib\derbyclient.jar;C:\Java\db-derby-10.17.1.0-bin\lib\derbyshared.jar"
 * -d .\out .\src\sprint2\BlackBook\Chap07_JDBC\question3\Sample.java
 * 
 * 実行
 * java -cp
 * ".\out;C:\Java\db-derby-10.17.1.0-bin\lib\derbyclient.jar;C:\Java\db-derby-10.17.1.0-bin\lib\derbyshared.jar"
 * sprint2.BlackBook.Chap07_JDBC.question3.Sample
 */
public class Sample {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample");
            System.out.println(con);
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
