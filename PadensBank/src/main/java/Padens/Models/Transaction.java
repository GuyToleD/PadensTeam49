package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Transaction {
    @JsonProperty
    private BigDecimal amount;
    @JsonProperty
    private Date date;
    @JsonProperty
    private String description;
    @JsonProperty
    private String category;
    @JsonProperty
    private int fromAccount;
    @JsonProperty
    private int toAccount;

    public Transaction() {}

    public Transaction(BigDecimal amount, Date date, String description, String category, int fromAccount, int toAccount) {
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.category = category;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    public BigDecimal amount() {
        return amount;
    }

    public Date date() {
        return date;
    }

    public String description() {
        return description;
    }

    public String category() {
        return category;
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
                rs.getDate("date"),
                rs.getString("description"),
                rs.getString("category"),
                rs.getInt("from_account_num"),
                rs.getInt("to_account_num")
        );
    }
}
