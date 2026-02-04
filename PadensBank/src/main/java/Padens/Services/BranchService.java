package Padens.Services;

import Padens.Models.Branch;
import Padens.Repositories.BranchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class BranchService {

    @Autowired
    private BranchRepository branchRepository;

    final Logger logger = LoggerFactory.getLogger(BranchService.class);

    public List<Branch> getAllBranches () throws SQLException {
        List<Branch> branches = branchRepository.getAllBranches();

        logger.info("Getting " + branches.size() + " branches from DB");

        return branches;
    }
}
