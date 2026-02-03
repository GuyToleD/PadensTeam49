package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Date;

public class Transaction {
    @JsonProperty
    private int id;
    @JsonProperty
    private BigDecimal amount;
    @JsonProperty
    private Date date;
    @JsonProperty
    private String description;
    @JsonProperty
    private int sourceAccount;
    @JsonProperty
    private int destAccount;

    public Transaction(int id, BigDecimal amount, Date date,
                       String description, int sourceAccount, int destAccount) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.sourceAccount = sourceAccount;
        this.destAccount = destAccount;
    }

    public Transaction() {}
}
