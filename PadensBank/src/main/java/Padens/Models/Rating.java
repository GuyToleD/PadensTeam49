package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Rating {
    @JsonProperty private int id;
    @JsonProperty private int accountNum;
    @JsonProperty private int ratingValue;
    @JsonProperty private LocalDate ratingDate;

    public Rating(int id, int accountNum, int ratingValue, LocalDate ratingDate) {
        this.id = id;
        this.accountNum = accountNum;
        this.ratingValue = ratingValue;
        this.ratingDate = ratingDate;
    }

    public Rating() {}

    public int id() {
        return this.id;
    }

    public int accountNum() {
        return this.accountNum;
    }

    public int ratingValue() {
        return this.ratingValue;
    }

    public LocalDate ratingDate() {
        return this.ratingDate;
    }

    public static Rating createRatingFromResultSet(ResultSet rs) throws SQLException {
        return new Rating(
                rs.getInt("id"),
                rs.getInt("account_num"),
                rs.getInt("rating_value"),
                rs.getDate("rating_date").toLocalDate()
        );
    }
}