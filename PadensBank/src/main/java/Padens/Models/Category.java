package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Category {
  @JsonProperty private int id;
  @JsonProperty private String categoryName;

  public Category(int id, String categoryName) {
    this.id = id;
    this.categoryName = categoryName;
  }

  public Category() {}

  public int id() {
    return this.id;
  }

  public String categoryName() {
    return this.categoryName;
  }

  public static Category createCategoryFromResultset(ResultSet resultSet) throws SQLException {
    return new Category(resultSet.getInt("id"), resultSet.getString("category_name"));
  }
}
