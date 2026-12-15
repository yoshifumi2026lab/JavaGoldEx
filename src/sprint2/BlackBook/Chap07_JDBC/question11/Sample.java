package sprint2.BlackBook.Chap07_JDBC.question11;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 
 * rs.next() を実行
 * 1行目に移動
 * ここで初めて getString() で値を取得できる
 * 
 * - rs.next() → 次の行に移動
 * - rs.getString(2) → 2列目の値を取得
 * - rs.getString("name") → name列の値を取得
 */
public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            var sql = "select * from emp";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();

                System.out.println(rs.getString(2));
                // 下記が修正コード
                // if (rs.next()) {
                // System.out.println(rs.getString(2));
                // }

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
