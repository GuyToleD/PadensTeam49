package Padens.Repositories;

import Padens.DBConnection;
import Padens.Models.Branch;
import Padens.Models.Rating;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(GET_ALL_BRANCHES_QUERY)) {

            while (rs.next()) {
                branches.add(Branch.createBranchFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new SQLException("SQLException -> " + e.getMessage());
        }

        return branches;
    }

}
