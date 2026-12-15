package sprint2.BlackBook.Chap07_JDBC.question14;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 * 
 */
public class ProcedureExample {
    public static void testProc(String name, int id) throws Exception {

        String connectionURL = "jdbc:default:connection";
        Connection con = DriverManager.getConnection(connectionURL);
        String sql = "UPDATE item SET name = ? WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setInt(2, id);
        ps.executeUpdate();
    }
}
