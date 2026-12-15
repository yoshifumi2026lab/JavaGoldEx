package sprint2.BlackBook.Chap07_JDBC.question8;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * DELETEはデータを検索して返すのではなく、データベースの行を削除する命令。
 * 
 * そのため、検索結果を格納する ResultSet は返ってこない。
 * 
 * JDBCでは、更新系SQLに executeQuery() を使用すると、通常 SQLException が発生
 * 
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "delete from item where id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ResultSet rs = ps.executeQuery();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
