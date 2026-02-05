package Padens.Services;

import Padens.Controllers.RatingController;
import Padens.Models.Transaction;
import Padens.Models.TransactionGraphItem;
import Padens.Repositories.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class TransactionService {

    final Logger logger = LoggerFactory.getLogger(RatingController.class);
    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> getTransactions (int accountId) throws SQLException {
        logger.info("Getting transactions for account: " + accountId);

        List<Transaction> transactions = transactionRepository.getTransactions(accountId);

        logger.info("Selected " + transactions.size() + " transactions");

        return transactions;
    }

    public List<BigDecimal> getOutcomeById(int accountId) throws SQLException {
        logger.info("Getting outcome for account: " + accountId);
        List<TransactionGraphItem> transactionGraphItems = this.transactionRepository.getOutcomeByAccountId(accountId);

        return this.fillInformation(transactionGraphItems);
    }

    public List<BigDecimal> getIncomeById(int accountId) throws SQLException {
        logger.info("Getting income for account: " + accountId);
        List<TransactionGraphItem> transactionGraphItems = this.transactionRepository.getIncomeByAccountId(accountId);

        return this.fillInformation(transactionGraphItems);
    }

    public void postTransaction(int account, Transaction transaction) throws SQLException {
        this.transactionRepository.postTransaction(account, transaction);
        logger.info("Posting transaction to db");
        this.transactionRepository.addAmountById(account, transaction.amount());
        logger.info("Added amount to destination account");
        this.transactionRepository.subAmountById(account, transaction.amount());
        logger.info("Reduced amount to destination account");
    }

    private List<BigDecimal> fillInformation(List<TransactionGraphItem> transactionGraphItems) {
        final int NUMBER_OF_MONTHS = 12;
        // Get the month 11 months ago
        int month = new Date().getMonth() + 2 % (NUMBER_OF_MONTHS - 1);
        int[] indexArray = new int[transactionGraphItems.size()];
        List<BigDecimal> sums = new ArrayList<>();

        // Initiate index array of months indexes - using acyclic formula
        for (int index = 0; index < transactionGraphItems.size(); index++) {
            indexArray[index] = month;
            month = (month) % NUMBER_OF_MONTHS + 1;
        }

        // Set array of the required numbers - if empty set to 0
        for (int index = 0; index < NUMBER_OF_MONTHS; index++) {
            if (index < transactionGraphItems.size()) {
                if (indexArray[index] != transactionGraphItems.get(index).getMonth()) {
                    sums.add(new BigDecimal(0));
                } else {
                    sums.add(transactionGraphItems.get(index).getAmount());
                }
            } else {
                sums.add(new BigDecimal(0));
            }
        }

        return sums;
    }
}
