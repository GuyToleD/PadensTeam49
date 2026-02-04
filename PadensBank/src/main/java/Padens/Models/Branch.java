package Padens.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;

public class Branch {
    @JsonProperty
    private int branchId;
    @JsonProperty
    private String address;
    @JsonProperty
    private String name;
    @JsonProperty
    private boolean hasAtm;
    @JsonProperty
    private boolean hasAccessibility;
    @JsonProperty
    private Time openTime;
    @JsonProperty
    private Time closeTime;

    public Branch () {}

    public Branch(int branchId, String address, String name, boolean hasAtm, boolean hasAccessibility, Time openTime, Time closeTime) {
        this.branchId = branchId;
        this.address = address;
        this.name = name;
        this.hasAtm = hasAtm;
        this.hasAccessibility = hasAccessibility;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    public int branchId() {
        return this.branchId;
    }

    public String address() {
        return this.address;
    }

    public String name() {
        return this.name;
    }

    public boolean hasAtm() {
        return this.hasAtm;
    }

    public boolean hasAccessibility() {
        return this.hasAccessibility;
    }

    public Time openTime() {
        return this.openTime;
    }

    public Time closeTime() {
        return this.closeTime;
    }

    public static Branch createBranchFromResultSet(ResultSet rs) throws SQLException {
        return new Branch(
                rs.getInt("branch_num"),
                rs.getString("address"),
                rs.getString("branch_name"),
                rs.getBoolean("has_atm"),
                rs.getBoolean("has_accessibility"),
                rs.getTime("opens_at"),
                rs.getTime("closes_at")
        );
    }
}
