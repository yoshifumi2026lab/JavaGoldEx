package sprint2.BlackBook.Chap07_JDBC.question10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 
 * インターフェース メソッド SQL文字列
 * Statement executeUpdate(String sql) 渡せる
 * PreparedStatement executeUpdate() 渡さない
 * PreparedStatement は Statement を継承しているけど、SQLを指定する引数付きメソッドはオーバーライドされておらず、使用できない
 * 
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "delete from item where id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 1);
                int result = ps.executeUpdate("update item set name = 'test' where id = ?");

                System.out.println(result);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
