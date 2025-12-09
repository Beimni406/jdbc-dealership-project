package com.yearup.dealership.db;

import com.yearup.dealership.models.LeaseContract;

public interface LeaseDao {
    void saveLeaseContract(LeaseContract contract);
}
