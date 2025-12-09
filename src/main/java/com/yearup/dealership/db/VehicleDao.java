package com.yearup.dealership.db;

import com.yearup.dealership.models.Vehicle;
import java.util.List;

public interface VehicleDao {

    void addVehicle(Vehicle vehicle);
    void updateVehicle(Vehicle vehicle);
    void removeVehicle(String vin);

    Vehicle getVehicleByVin(String vin);
    List<Vehicle> getAllVehicles();

    List<Vehicle> searchByPriceRange(double minPrice, double maxPrice);
    List<Vehicle> searchByMakeModel(String make, String model);
    List<Vehicle> searchByYearRange(int minYear, int maxYear);
    List<Vehicle> searchByColor(String color);
    List<Vehicle> searchByMileageRange(int minMileage, int maxMileage);
    List<Vehicle> searchByType(String type);
}
