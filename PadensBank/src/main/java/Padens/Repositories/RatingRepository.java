package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Rating;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RatingRepository {

    private static final String GET_ALL_RATINGS_QUERY =
            "SELECT id, account_num, rating_value, rating_date FROM padens.ratings";

    private static final String INSERT_RATING_QUERY =
            "INSERT INTO padens.ratings (account_num, rating_value, rating_date) VALUES (?, ?, ?)";

    public List<Rating> getRatings() throws SQLException {
        List<Rating> ratings = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(GET_ALL_RATINGS_QUERY)) {

            while (rs.next()) {
                ratings.add(Rating.createRatingFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return ratings;
    }

    public boolean addRating(Rating rating) throws SQLException {
        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(INSERT_RATING_QUERY)) {

            ps.setInt(1, rating.accountNum());
            ps.setInt(2, rating.ratingValue());
            ps.setDate(3, Date.valueOf(rating.ratingDate()));

            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }
    }
}