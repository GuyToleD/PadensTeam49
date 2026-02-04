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
    private TransactionRepository transactionRepository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<BigDecimal> getOutcomeById(int accountId) throws SQLException {
        logger.info("Getting outcome for accoutn: " + accountId);
        List<TransactionGraphItem> transactionGraphItems = this.transactionRepository.getOutcomeByAccountId(accountId);

        return this.fillInformation(transactionGraphItems);
    }

    public List<BigDecimal> getIncomeById(int accountId) throws SQLException {
        logger.info("Getting income for accoutn: " + accountId);
        List<TransactionGraphItem> transactionGraphItems = this.transactionRepository.getIncomeByAccountId(accountId);

        return this.fillInformation(transactionGraphItems);
    }

    private List<BigDecimal> fillInformation(List<TransactionGraphItem> transactionGraphItems) {
        int month = new Date().getMonth() + 2;
        int[] indexArray = new int[transactionGraphItems.size()];
        List<BigDecimal> sums = new ArrayList<>();

        for (int index = 0; index < transactionGraphItems.size(); index++) {
            indexArray[index] = month;
            month = (month) % 12 + 1;
        }

        for (int index = 0; index < 12; index++) {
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
