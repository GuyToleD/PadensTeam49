package Padens;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
  private static DBConnection instance;
  private Connection connection;
  private static final String SERVER_ADDRESS = "jdbc:postgresql://localhost:5432/postgres";
  private static final String USERNAME = "postgres";
  private static final String PASSWORD = "postgres";

  private DBConnection() {
    try {
      this.connection = DriverManager.getConnection(SERVER_ADDRESS, USERNAME, PASSWORD);
    } catch (SQLException e) {
      System.out.println("Failed Connecting to DB " + e.getMessage());
    }
  }

  public Connection connection() {
    return this.connection;
  }

  public static DBConnection instance() throws SQLException {
    if (instance == null || instance.connection.isClosed()) {
      instance = new DBConnection();
    }

    return instance;
  }
}
