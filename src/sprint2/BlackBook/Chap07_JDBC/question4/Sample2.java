package sprint2.BlackBook.Chap07_JDBC.question4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * executeQuery() SELECT文を実行
 * ResultSet 検索結果を保持
 * rs.next() 次の行に移動
 * "getString(""name"")" name列の値を取得
 * 
 * 例えばDBに次のデータ
 * id name
 * 1 りんご
 * 2 みかん
 * 3 バナナ
 * 
 * 
 * カーソル
 * 簡単にいうと 検索結果のどの行を読み取っているかを示す目印
 */
public class Sample2 {
    public static void main(String[] args) {

        String url = "jdbc:derby://localhost:1527/data/Sample";
        String sql = "select * from item where id = ?";

        try (Connection con = DriverManager.getConnection(url); PreparedStatement ps = con.prepareStatement(sql)) {
            for (String id : args) {
                // SQLの1番目の ? にIDを設定
                ps.setInt(1, Integer.parseInt(id));
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getString("name"));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
