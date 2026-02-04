package Padens.Services;

import Padens.Controllers.RatingController;
import Padens.Models.Transaction;
import Padens.Repositories.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {

    final Logger logger = LoggerFactory.getLogger(RatingController.class);
    private TransactionRepository transactionRepository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> getOutcomeById(int accountId) throws SQLException {
        logger.info("Getting outcome for accoutn: " + accountId);
        return this.transactionRepository.getOutcomeByAccountId(accountId);
    }

    public List<Transaction> getIncomeById(int accountId) throws SQLException {
        logger.info("Getting income for accoutn: " + accountId);
        return this.transactionRepository.getIncomeByAccountId(accountId);
    }
}
