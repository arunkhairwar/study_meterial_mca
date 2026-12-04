import java.sql.*;
public class JdbcDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        try (Connection con = DriverManager.getConnection(url, "root", "pass");  // 1-2 load+connect
             Statement st = con.createStatement();                               // 3 statement
             ResultSet rs = st.executeQuery("SELECT roll, name FROM student")) {  // 4 execute
            while (rs.next()) {                                                   // 5 process
                System.out.println(rs.getInt("roll") + "  " + rs.getString("name"));
            }
        } catch (SQLException e) {                                                // 6 close (auto)
            System.out.println("DB error: " + e.getMessage());
        }
    }
}
