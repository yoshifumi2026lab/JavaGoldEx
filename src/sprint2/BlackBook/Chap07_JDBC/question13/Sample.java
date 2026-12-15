package sprint2.BlackBook.Chap07_JDBC.question13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;

/**
 * addBatch() 実行内容を蓄積
 * executeBatch() 蓄積したSQLをまとめて実行
 * clearBatch() 蓄積したSQLをクリア
 * 
 * 
 * executeBatch() の戻り値には、次の特殊な値が入る場合
 * Statement.SUCCESS_NO_INFO 正常終了したが、更新件数は不明
 * Statement.EXECUTE_FAILED バッチ内のSQL実行に失敗
 */
public class Sample {
    public static void main(String[] args) {

        String[] names = { "apple", "banana", "orange" };
        var sql = "insert into item values(?,?)";
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                int i = 10;
                for (String name : names) {
                    ps.setInt(1, i);
                    ps.setString(2, name);
                    ps.addBatch();
                    i++;
                }
                int[] results = ps.executeBatch();
                System.out.println(Arrays.toString(results));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
