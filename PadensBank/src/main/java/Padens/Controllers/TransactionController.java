package Padens.Controllers;

import Padens.Models.Transaction;
import Padens.Services.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    final Logger logger = LoggerFactory.getLogger(RatingController.class);
    @Autowired
    private TransactionService transactionService;

    @GetMapping("/{accountId}")
    public ResponseEntity<Object> getTransactions (@PathVariable int accountId) {
        try {
            logger.info("Getting all transactions");
            return ResponseEntity.ok(this.transactionService.getTransactions(accountId));
        } catch (Exception e) {
            logger.error("Error getting all outcomes", e);

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{accountId}/outcome")
    public ResponseEntity<Object> getOutcomeById(@PathVariable int accountId) {
        try {
            return ResponseEntity.ok(this.transactionService.getOutcomeById(accountId));
        } catch (Exception e) {
            logger.error("Error getting all outcomes", e);

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{accountId}/income")
    public ResponseEntity<Object> getIncomeById(@PathVariable int accountId) {
        try {
            return ResponseEntity.ok(this.transactionService.getIncomeById(accountId));
        } catch (Exception e) {
            logger.error("Error getting all incomes", e);

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{accountId}")
    public ResponseEntity<Object> postTransaction(@PathVariable int accountId, @RequestBody Transaction transaction) {
        try {
            this.transactionService.postTransaction(accountId, transaction);

            return new ResponseEntity<>(HttpStatus.OK);
        } catch (SQLException sqlException) {
            logger.error("Destination account not found ", sqlException);

            return new ResponseEntity<>(sqlException.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Error posting transaction for id: " + accountId, e);

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
