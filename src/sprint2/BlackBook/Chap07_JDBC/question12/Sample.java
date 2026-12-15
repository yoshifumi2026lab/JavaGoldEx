package sprint2.BlackBook.Chap07_JDBC.question12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * executeQuery() ResultSet SELECTの結果取得
 * executeUpdate() int INSERT・UPDATE・DELETEの変更件数
 * execute() boolean SQLの実行結果がResultSetかどうか
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "select count(*) from item";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                System.out.println(ps.execute());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
