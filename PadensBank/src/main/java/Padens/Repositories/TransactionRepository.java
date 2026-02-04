package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Rating;
import Padens.Models.Transaction;
import Padens.Models.TransactionGraphItem;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> getTransactions (int accountId) throws SQLException {
        final String TRANSACTION_QUERY = "SELECT amount, date, description, from_account_num, to_account_num\n" +
                "FROM padens.transaction\n" +
                "WHERE from_account_num = ?\n" +
                "OR to_account_num = ?\n" +
                "ORDER BY date DESC\n" +
                "LIMIT 5;";

        List<Transaction> transactions = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(TRANSACTION_QUERY)) {

            ps.setInt(1, accountId);
            ps.setInt(2, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                transactions.add(Transaction.createTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return transactions;
    }


    public List<TransactionGraphItem> getOutcomeByAccountId(int accountId) throws SQLException {
        final String OUTCOMES_QUERY = "SELECT SUM(amount) as amount, EXTRACT(MONTH FROM date) as month\n" +
                "FROM padens.transaction\n" +
                "WHERE ? = from_account_num\n" +
                "AND ((EXTRACT(YEAR FROM date) = EXTRACT(YEAR FROM CURRENT_DATE) - 1\n" +
                "AND EXTRACT(MONTH FROM date) > EXTRACT(MONTH FROM CURRENT_DATE))\n" +
                "OR (EXTRACT(YEAR FROM date) = EXTRACT(YEAR FROM CURRENT_DATE)\n" +
                "AND EXTRACT(MONTH FROM date) <= EXTRACT(MONTH FROM CURRENT_DATE)))\n" +
                "GROUP BY EXTRACT(YEAR FROM date), EXTRACT(MONTH FROM date)\n" +
                "ORDER BY EXTRACT(YEAR FROM date), EXTRACT(MONTH FROM date);";

        ArrayList<TransactionGraphItem> outcomes = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(OUTCOMES_QUERY)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                outcomes.add(TransactionGraphItem.createTransactionGraphItemFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return outcomes;
    }

    public List<TransactionGraphItem> getIncomeByAccountId(int accountId) throws SQLException {
        final String OUTCOMES_QUERY = "SELECT SUM(amount) as amount, EXTRACT(MONTH FROM date) as month\n" +
                "FROM padens.transaction\n" +
                "WHERE ? = to_account_num\n" +
                "AND ((EXTRACT(YEAR FROM date) = EXTRACT(YEAR FROM CURRENT_DATE) - 1\n" +
                "AND EXTRACT(MONTH FROM date) > EXTRACT(MONTH FROM CURRENT_DATE))\n" +
                "OR (EXTRACT(YEAR FROM date) = EXTRACT(YEAR FROM CURRENT_DATE)\n" +
                "AND EXTRACT(MONTH FROM date) <= EXTRACT(MONTH FROM CURRENT_DATE)))\n" +
                "GROUP BY EXTRACT(YEAR FROM date), EXTRACT(MONTH FROM date)\n" +
                "ORDER BY EXTRACT(YEAR FROM date), EXTRACT(MONTH FROM date);";

        ArrayList<TransactionGraphItem> income = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(OUTCOMES_QUERY)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                income.add(TransactionGraphItem.createTransactionGraphItemFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return income;
    }
}
