package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Inquiry;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class InquiryRepository {

    public void addInquiry(Inquiry inquiry) throws SQLException {
        final String INSERT_INQUIRY_SQL =
                "INSERT INTO padens.inquiries (account_num, first_name, last_name, detail, inquiry_date) VALUES (?, ?, ?, ?, now())";

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement ps = connection.prepareStatement(INSERT_INQUIRY_SQL)) {

            ps.setInt(1, inquiry.getAccountNum());
            ps.setString(2, inquiry.getFirstName());
            ps.setString(3, inquiry.getLastName());
            ps.setString(4, inquiry.getDetail());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Error inserting inquiry: " + e.getMessage());
        }
    }
}
