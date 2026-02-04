package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Branch;
import Padens.Models.Rating;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BranchRepository {
    public List<Branch> getAllBranches () throws SQLException {
        final String GET_ALL_BRANCHES_QUERY =
                "SELECT branch_num, address, branch_name, has_atm, has_accessibility, opens_at, closes_at\n" +
                "FROM padens.branch;";

        List<Branch> branches = new ArrayList<>();

        try (Connection connection = DBConnection.instance().connection();
             PreparedStatement statement = connection.prepareStatement(GET_ALL_BRANCHES_QUERY);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                branches.add(Branch.createBranchFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return branches;
    }

}
