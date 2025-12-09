✅ 1. Search Vehicles

Search by:

Price range

Make & model

Year range

Color

Mileage range

Vehicle type

✅ 2. Add a Vehicle

User enters:

Make

Model

Year

Color

Mileage

Price

Type

Dealership ID

A random VIN is generated automatically.

Vehicle is saved to:

vehicles table

inventory table

✅Sample
<img width="1920" height="1200" alt="Screenshot (41)" src="https://github.com/user-attachments/assets/11e8075e-315b-4a57-8b02-36e0ac826a13" />



✅ 3. Add a Contract

Two contract types:

Sales contract

Lease contract

Saved to MySQL using DAO implementations.

✅ 4. Remove a Vehicle

Deletes vehicle from:

inventory

vehicles

🧠 Design Pattern: DAO (Data Access Object)

The project uses interfaces + implementation classes to separate:

Database logic

Business logic

Menu/UI logic

Example:

VehicleDao.java   → interface
VehicleDaoImpl.java → JDBC logic
Main.java → user interaction


This makes the project easier to maintain and expand.

📦 Dependencies

MySQL Connector

Apache Commons DBCP2

Java 17

Maven

👨‍💻 Author

Beimnet Kifle
