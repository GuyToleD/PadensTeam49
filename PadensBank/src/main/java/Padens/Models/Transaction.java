package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Transaction {
    @JsonProperty
    private BigDecimal amount;
    @JsonProperty
    private LocalDate date;
    @JsonProperty
    private String description;
    @JsonProperty
    private int fromAccount;
    @JsonProperty
    private int toAccount;

    public Transaction() {}

    public Transaction(BigDecimal amount, LocalDate date, String description, int fromAccount, int toAccount) {
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    public BigDecimal amount() {
        return amount;
    }

    public LocalDate date() {
        return date;
    }

    public String description() {
        return description;
    }

    public int fromAccount() {
        return fromAccount;
    }

    public int toAccount() {
        return toAccount;
    }

    public static Transaction createTransactionFromResultSet(ResultSet rs) throws SQLException {
        return new Transaction(
                rs.getBigDecimal("amount"),
                rs.getDate("date").toLocalDate(),
                rs.getString("description"),
                rs.getInt("from_account_num"),
                rs.getInt("to_account_num")
        );
    }
}
