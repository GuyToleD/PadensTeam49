package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionGraphItem {
    @JsonProperty
    private BigDecimal amount;

    @JsonProperty
    private int month;

    public TransactionGraphItem(BigDecimal amount, int month) {
        this.amount = amount;
        this.month = month;
    }

    public TransactionGraphItem() {}

    public static TransactionGraphItem createTransactionGraphItemFromResultSet(ResultSet rs) throws SQLException {
        return new TransactionGraphItem(
                rs.getBigDecimal("amount"),
                rs.getInt("month")
        );
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public int getMonth() {
        return month;
    }
}
