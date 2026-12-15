package sprint2.BlackBook.Chap07_JDBC.question9;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 
 * 戻り値 result には、追加された行数が入る
 * 
 * ※ 1 と 2 は配列の添字ではなく、SQL文の ? の番号
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "insert into item values(?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 2);
                ps.setString(2, "sample");
                int result = ps.executeUpdate();

                System.out.println(result);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
