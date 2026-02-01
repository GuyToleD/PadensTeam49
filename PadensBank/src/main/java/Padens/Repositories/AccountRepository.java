package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Account;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AccountRepository {

  public Account getAccountLogin(int accountNum, String password) throws SQLException {
    final String GET_ACCOUNT_QUERY =
        "SELECT account_num, balance, first_name, last_name, password "
            + "FROM  padens.account"
            + " WHERE account_num= ?"
            + " AND password= ?";

    Account account = null;
    try (Connection connection = DBConnection.instance().connection();
        PreparedStatement statement = connection.prepareStatement(GET_ACCOUNT_QUERY)) {

      statement.setInt(1, accountNum);
      statement.setString(2, password);
      ResultSet resultSet = statement.executeQuery();

      if (resultSet.next()) {
        account = Account.createAccountFromResultset(resultSet);
      }
    } catch (SQLException exception) {
      throw new SQLException("SQLException -> " + exception.getMessage());
    }

    return account;
  }

}
