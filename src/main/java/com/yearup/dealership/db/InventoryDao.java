package com.yearup.dealership.db;

public interface InventoryDao {
    void addVehicleToInventory(int dealershipId, String vin);
    void removeVehicleFromInventory(String vin);
}
