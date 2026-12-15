package sprint2.BlackBook.Chap07_JDBC.question7;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 
 * ps.setInt(0, 1);
 * 第一引数は１から始まる番号
 * 
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "delete from item where id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(0, 1);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
