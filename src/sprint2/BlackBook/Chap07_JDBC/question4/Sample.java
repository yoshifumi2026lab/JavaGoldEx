package sprint2.BlackBook.Chap07_JDBC.question4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sample {
    public static void main(String[] args) {
        // Connection con = null;
        // try {
        // con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample");

        // System.out.println(con);

        // } catch (SQLException e) {
        // throw new RuntimeException();
        // } finally {
        // if (con != null) {
        // try {
        // con.close();
        // } catch (SQLException e) {
        // throw new RuntimeException(e);
        // }
        // }
        // }

        try (Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/data/Sample")) {
            System.out.println(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
