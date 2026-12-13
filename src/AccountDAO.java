import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    public BankAccount getAccount(String accNumber) {

        String query = "SELECT * FROM accounts WHERE accNumber = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, accNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String name = rs.getString("name");
                String accountNumber = rs.getString("accNumber");
                double balance = rs.getDouble("balance");

                return new BankAccount(name, accountNumber, balance);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
