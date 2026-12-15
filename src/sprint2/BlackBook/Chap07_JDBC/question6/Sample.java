package sprint2.BlackBook.Chap07_JDBC.question6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * PreparedStatement 準備された文
 * 
 * prepareStatement() 準備する
 * 
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "select * from items";
            try (PreparedStatement ps = con.prepareStatement(sql)) {

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
