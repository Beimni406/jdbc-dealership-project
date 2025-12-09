package com.yearup.dealership.db;

import com.yearup.dealership.models.LeaseContract;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LeaseDaoImpl implements LeaseDao {

    private final DataSource dataSource;

    public LeaseDaoImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void saveLeaseContract(LeaseContract contract) {
        String sql = "INSERT INTO lease_contracts (VIN, lease_start, lease_end, monthly_payment) VALUES (?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, contract.getVin());
            stmt.setDate(2, java.sql.Date.valueOf(contract.getLeaseStart()));
            stmt.setDate(3, java.sql.Date.valueOf(contract.getLeaseEnd()));
            stmt.setDouble(4, contract.getMonthlyPayment());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
