BLOOD BANK MANAGEMENT SYSTEM - SQLITE JDBC PRACTICAL

Files:
- Main.java: starts the application
- Login.java: login screen (default username: admin, password: 1234)
- Dashboard.java: opens the different screens
- CreateDatabase.java: creates tables and inserts initial inventory/login data
- DBConnection.java: connects to bloodbank.db using SQLite JDBC
- DonorRegistration.java: inserts donor records
- BloodDonation.java: records donations and updates inventory
- BloodRequest.java: records blood requests
- BloodInventory.java: displays current stock
- Reports.java: displays the latest donor/donation/request or inventory
- SimpleCRUD.java: console-based INSERT, SELECT, UPDATE and DELETE example

REQUIREMENTS:
1. Install a JDK.
2. Add the SQLite JDBC driver (sqlite-jdbc JAR) to the project libraries/classpath.
3. Keep all .java files in the same project folder.
4. Run Main.java.
5. The file bloodbank.db is created automatically in the application's working directory.

LOGIN:
Username: admin
Password: 1234

IMPORTANT:
- This is a beginner college practical, not a production system.
- The database file is created automatically; do not create it manually.
- SimpleCRUD uses a separate table named crud_donor inside the same bloodbank.db file.
- Do not upload private credentials. The sample login is only for demonstration.
