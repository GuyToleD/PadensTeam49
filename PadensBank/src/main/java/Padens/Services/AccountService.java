package Padens.Services;

import Padens.Models.Account;
import Padens.Repositories.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    final Logger logger = LoggerFactory.getLogger(AccountService.class);

    public Account getAccountLogin(int accountNum, String password) throws SQLException {
        logger.info("Getting account by number: " + accountNum);

        return accountRepository.getAccountLogin(accountNum, password);
    }
}
