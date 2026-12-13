import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayAccounts {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/banking_system";
        String username = "root";
        String password = "";

        String query = "SELECT * FROM accounts";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Account Holder: " + rs.getString("account_holder"));
                System.out.println("Balance: " + rs.getDouble("balance"));

                System.out.println("--------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

