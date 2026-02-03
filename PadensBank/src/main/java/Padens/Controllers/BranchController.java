package Padens.Controllers;

import Padens.Models.Branch;
import Padens.Models.Category;
import Padens.Services.BranchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/branches")
public class BranchController {

    @Autowired
    private BranchService branchService;

    final Logger logger = LoggerFactory.getLogger(BranchController.class);

    @GetMapping("")
    public ResponseEntity<Object> getAllCategories() {
        try {
            List<Branch> branches = this.branchService.getAllBranches();

            return ResponseEntity.ok(branches);
        } catch (Exception exception) {
            logger.error("Error getting all branches");

            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
