package com.yearup.dealership.Main;

import com.yearup.dealership.db.*;
import com.yearup.dealership.models.LeaseContract;
import com.yearup.dealership.models.SalesContract;
import com.yearup.dealership.models.Vehicle;

import org.apache.commons.dbcp2.BasicDataSource;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Usage: java Main <db-username> <db-password>");
            return;
        }

        String username = args[0];
        String password = args[1];

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/car_dealership");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        // DAO INSTANCES
        VehicleDao vehicleDao = new VehicleDaoImpl(dataSource);
        InventoryDao inventoryDao = new InventoryDaoImpl(dataSource);
        SalesDao salesDao = new SalesDaoImpl(dataSource);
        LeaseDao leaseDao = new LeaseDaoImpl(dataSource);

        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n==== MAIN MENU ====");
            System.out.println("1. Search Vehicles");
            System.out.println("2. Add Vehicle");
            System.out.println("3. Add Contract (Sales or Lease)");
            System.out.println("4. Remove Vehicle");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> searchVehiclesMenu(vehicleDao, scanner);
                case 2 -> addVehicleMenu(vehicleDao, inventoryDao, scanner);
                case 3 -> addContractMenu(salesDao, leaseDao, scanner);
                case 4 -> removeVehicleMenu(vehicleDao, inventoryDao, scanner);
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    // ---------------------------------------------------------------
    // ADD CONTRACT
    // ---------------------------------------------------------------
    private static void addContractMenu(SalesDao salesDao, LeaseDao leaseDao, Scanner scanner) {
        System.out.print("Enter VIN: ");
        String vin = scanner.nextLine();

        System.out.println("\n1. Sales Contract");
        System.out.println("2. Lease Contract");
        System.out.print("Choose contract type: ");
        int type = scanner.nextInt();
        scanner.nextLine();

        switch (type) {
            case 1 -> addSalesContract(salesDao, vin, scanner);
            case 2 -> addLeaseContract(leaseDao, vin, scanner);
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void addSalesContract(SalesDao salesDao, String vin, Scanner scanner) {
        System.out.print("Enter sale date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        SalesContract contract = new SalesContract(vin, date, price);
        salesDao.saveSalesContract(contract);

        System.out.println("Sales contract saved.");
    }

    private static void addLeaseContract(LeaseDao leaseDao, String vin, Scanner scanner) {
        System.out.print("Enter lease start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter lease end date (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter monthly payment: ");
        double monthly = scanner.nextDouble();
        scanner.nextLine();

        LeaseContract contract = new LeaseContract(vin, start, end, monthly);
        leaseDao.saveLeaseContract(contract);

        System.out.println("Lease contract saved.");
    }

    // ---------------------------------------------------------------
    // SEARCH VEHICLES MENU
    // ---------------------------------------------------------------
    private static void searchVehiclesMenu(VehicleDao vehicleDao, Scanner scanner) {

        boolean back = false;

        while (!back) {
            System.out.println("\n==== SEARCH MENU ====");
            System.out.println("1. Search by Price Range");
            System.out.println("2. Search by Make & Model");
            System.out.println("3. Search by Year Range");
            System.out.println("4. Search by Color");
            System.out.println("5. Search by Mileage Range");
            System.out.println("6. Search by Type");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> searchByPriceRange(vehicleDao, scanner);
                case 2 -> searchByMakeModel(vehicleDao, scanner);
                case 3 -> searchByYearRange(vehicleDao, scanner);
                case 4 -> searchByColor(vehicleDao, scanner);
                case 5 -> searchByMileageRange(vehicleDao, scanner);
                case 6 -> searchByType(vehicleDao, scanner);
                case 7 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void searchByPriceRange(VehicleDao vehicleDao, Scanner scanner) {
        System.out.print("Min price: ");
        double min = scanner.nextDouble();
        System.out.print("Max price: ");
        double max = scanner.nextDouble();
        scanner.nextLine();

        displaySearchResults(vehicleDao.searchByPriceRange(min, max));
    }

    private static void searchByMakeModel(VehicleDao vehicleDao, Scanner scanner) {
        System.out.print("Enter make: ");
        String make = scanner.nextLine();

        System.out.print("Enter model: ");
        String model = scanner.nextLine();

        displaySearchResults(vehicleDao.searchByMakeModel(make, model));
    }

    private static void searchByYearRange(VehicleDao vehicleDao, Scanner scanner) {
        System.out.print("Min year: ");
        int min = scanner.nextInt();

        System.out.print("Max year: ");
        int max = scanner.nextInt();
        scanner.nextLine();

        displaySearchResults(vehicleDao.searchByYearRange(min, max));
    }

    private static void searchByColor(VehicleDao vehicleDao, Scanner scanner) {
        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        displaySearchResults(vehicleDao.searchByColor(color));
    }

    private static void searchByMileageRange(VehicleDao vehicleDao, Scanner scanner) {
        System.out.print("Min mileage: ");
        int min = scanner.nextInt();

        System.out.print("Max mileage: ");
        int max = scanner.nextInt();
        scanner.nextLine();

        displaySearchResults(vehicleDao.searchByMileageRange(min, max));
    }

    private static void searchByType(VehicleDao vehicleDao, Scanner scanner) {
        System.out.print("Enter type (SUV, Sedan, Truck, etc.): ");
        String type = scanner.nextLine();

        displaySearchResults(vehicleDao.searchByType(type));
    }

    private static void displaySearchResults(List<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        System.out.println("\n--- SEARCH RESULTS ---");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }

    // ---------------------------------------------------------------
    // ADD VEHICLE
    // ---------------------------------------------------------------
    private static void addVehicleMenu(VehicleDao vehicleDao,
                                       InventoryDao inventoryDao,
                                       Scanner scanner) {

        String vin = generateRandomVin();

        System.out.print("Enter make: ");
        String make = scanner.nextLine();

        System.out.print("Enter model: ");
        String model = scanner.nextLine();

        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        System.out.print("Enter mileage: ");
        int mileage = scanner.nextInt();

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter type: ");
        String type = scanner.nextLine();

        System.out.print("Enter dealership ID: ");
        int dealershipId = scanner.nextInt();
        scanner.nextLine();

        Vehicle vehicle = new Vehicle(
                vin, make, model, year, false, color, type, mileage, price
        );

        vehicleDao.addVehicle(vehicle);
        inventoryDao.addVehicleToInventory(dealershipId, vin);

        System.out.println("Vehicle added successfully.");
    }

    // ---------------------------------------------------------------
    // REMOVE VEHICLE
    // ---------------------------------------------------------------
    private static void removeVehicleMenu(VehicleDao vehicleDao,
                                          InventoryDao inventoryDao,
                                          Scanner scanner) {

        System.out.print("Enter VIN to remove: ");
        String vin = scanner.nextLine();

        inventoryDao.removeVehicleFromInventory(vin);
        vehicleDao.removeVehicle(vin);

        System.out.println("Vehicle removed successfully.");
    }

    // ---------------------------------------------------------------
    // VIN GENERATOR
    // ---------------------------------------------------------------
    public static String generateRandomVin() {
        return UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 17)
                .toUpperCase();
    }
}
