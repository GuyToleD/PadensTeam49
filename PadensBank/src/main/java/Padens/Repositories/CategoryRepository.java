package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Category;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoryRepository {
  public List<Category> getCategories() throws SQLException {
    final String GET_ALL_CATEGORIES_QUERY = "SELECT id, category_name " + "FROM  padens.category";
    List<Category> categories = new ArrayList<>();

    try (Connection connection = DBConnection.instance().connection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(GET_ALL_CATEGORIES_QUERY)) {

      while (resultSet.next()) {
        categories.add(Category.createCategoryFromResultset(resultSet));
      }
    } catch (SQLException exception) {
      throw new SQLException("SQLException -> " + exception.getMessage());
    }

    return categories;
  }

  public Category getCategoryById(int id) throws SQLException {
    final String GET_CATEGORY_QUERY =
        "SELECT id, category_name " + "FROM  padens.category" + " WHERE id= ?";
    Category category = null;
    try (Connection connection = DBConnection.instance().connection();
         PreparedStatement statement = connection.prepareStatement(GET_CATEGORY_QUERY)) {

      statement.setInt(1, id);
      ResultSet resultSet = statement.executeQuery();

      if (resultSet.next()) {
        category = Category.createCategoryFromResultset(resultSet);
      }

    } catch (SQLException exception) {
      throw new SQLException("SQLException -> " + exception.getMessage());
    }

    return category;
  }
}
