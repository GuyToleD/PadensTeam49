package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class Inquiry {
    @JsonProperty private int id;
    @JsonProperty private String firstName;
    @JsonProperty private String lastName;
    @JsonProperty private int accountNum;
    @JsonProperty private String detail;
    @JsonProperty private LocalDateTime inquiryDate;

    public Inquiry() {}

    public Inquiry(int id, String firstName, String lastName, int accountNum, String detail, LocalDateTime inquiryDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountNum = accountNum;
        this.detail = detail;
        this.inquiryDate = inquiryDate;
    }

    public Inquiry(String firstName, String lastName, int accountNum, String detail) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountNum = accountNum;
        this.detail = detail;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAccountNum() {
        return accountNum;
    }

    public String getDetail() {
        return detail;
    }

    public LocalDateTime getInquiryDate() {
        return inquiryDate;
    }

    public static Inquiry createFromResultSet(ResultSet rs) throws SQLException {
        return new Inquiry(
                rs.getInt("id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getInt("account_num"),
                rs.getString("detail"),
                rs.getTimestamp("inquiry_date").toLocalDateTime()
        );
    }
}
