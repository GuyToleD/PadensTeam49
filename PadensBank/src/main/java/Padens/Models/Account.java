package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Account {
  @JsonProperty private int accountNum;
  @JsonProperty private double balance;
  @JsonProperty private String firstName;
  @JsonProperty private String lastName;
  @JsonProperty private String password;

  public Account(
      int accountNum, double balance, String firstName, String lastName, String password) {
    this.accountNum = accountNum;
    this.balance = balance;
    this.firstName = firstName;
    this.lastName = lastName;
    this.password = password;
  }

  public Account() {}

  public int accountNum() {
    return this.accountNum;
  }

  public double balance() {
    return this.balance;
  }

  public String firstName() {
    return this.firstName;
  }

  public String lastName() {
    return this.lastName;
  }

  public String password() {
    return this.password;
  }

  public static Account createAccountFromResultset(ResultSet resultSet) throws SQLException {
    return  new Account(
            resultSet.getInt("account_num"),
            resultSet.getDouble("balance"),
            resultSet.getString("first_name"),
            resultSet.getString("last_name"),
            resultSet.getString("password"));
  }
}
