import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertAccount {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/banking_system";
        String username = "root";
        String password = "";

        String query = "INSERT INTO accounts (account_holder, balance) VALUES (?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "Test User");
            ps.setDouble(2, 5000);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account inserted successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
