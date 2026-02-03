package Padens.Repositories;

import Padens.Models.Transaction;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> getTransactionsByAccountId(int accountId) {
        final String TRANSACTIONS = "";

        return null;
    }
}
