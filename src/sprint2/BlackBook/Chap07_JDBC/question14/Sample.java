package sprint2.BlackBook.Chap07_JDBC.question14;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.SQLException;

public class Sample {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            String proc = "CALL UPDATE_ITEM(?,?)";
            try (CallableStatement cs = con.prepareCall(proc)) {
                cs.setString(1, "call procedure");
                cs.setInt(2, 1);
                cs.execute();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
