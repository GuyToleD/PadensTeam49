package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class Transaction {
    @JsonProperty
    private BigDecimal amount;

    public Transaction(BigDecimal amount) {
        this.amount = amount;
    }

    public Transaction() {}

    public static Transaction createTransactionFromResultSet(ResultSet rs) throws SQLException {
        return new Transaction(
                rs.getBigDecimal("amount")
        );
    }
}
