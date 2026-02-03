package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Rating;
import Padens.Models.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> getOutcomeByAccountId(int accountId) throws SQLException {
        final String OUTCOMES_QUERY = "SELECT *\n" +
                                    "FROM padens.transaction\n" +
                                    "WHERE ? = from_account_num";

        ArrayList<Transaction> outcomes = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(OUTCOMES_QUERY)) {

            while (rs.next()) {
                outcomes.add(Transaction.createTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return outcomes;
    }
}
