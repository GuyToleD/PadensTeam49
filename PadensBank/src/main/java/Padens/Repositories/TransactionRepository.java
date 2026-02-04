package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Rating;
import Padens.Models.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {


    public List<Transaction> getOutcomeByAccountId(int accountId) throws SQLException {
        final String OUTCOMES_QUERY = "SELECT SUM(amount) as amount\n" +
                "FROM padens.transaction\n" +
                "WHERE ? = from_account_num\n" +
                "GROUP BY EXTRACT(MONTH FROM date);";

        ArrayList<Transaction> outcomes = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(OUTCOMES_QUERY)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                outcomes.add(Transaction.createTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return outcomes;
    }

    public List<Transaction> getIncomeByAccountId(int accountId) throws SQLException {
        final String OUTCOMES_QUERY = "SELECT SUM(amount) as amount\n" +
                "FROM padens.transaction\n" +
                "WHERE ? = to_account_num\n" +
                "GROUP BY EXTRACT(MONTH FROM date);";

        ArrayList<Transaction> income = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(OUTCOMES_QUERY)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                income.add(Transaction.createTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return income;
    }
}
