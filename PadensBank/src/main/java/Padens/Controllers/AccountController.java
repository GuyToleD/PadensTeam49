package Padens.Controllers;

import Padens.Models.Account;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import Padens.Services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    final Logger logger = LoggerFactory.getLogger(AccountController.class);

    @GetMapping("/login/{accountNum}/{password}")
    public ResponseEntity<Object> login(@PathVariable int accountNum, @PathVariable String password) {
        try {
            Account user = this.accountService.getAccountLogin(accountNum, password);
            HttpStatus hts;

            if (user != null) {
                hts = HttpStatus.OK;
            } else {
                hts = HttpStatus.NOT_FOUND;
            }

            return new ResponseEntity<>(user, hts);
        } catch (Exception exception) {
            logger.error("Error logging in to account number: " + accountNum);

            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
