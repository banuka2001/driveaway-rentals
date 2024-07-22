package RentACar;

public class SQLstatements {

    public String setCreateDatabaseSQL() {
        String createDatabaseSQL = "CREATE DATABASE IF NOT EXISTS CarAgencyDB";
        return createDatabaseSQL;
    }

    // Create Table queries
    public String createCarDetails () {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS CarDetails (" +
                "    Car_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "    Brand_Name VARCHAR(50), " +
                "    Model_Name VARCHAR(50)," +
                "    Model_Year INT, " +
                "    Cost DECIMAL(10, 2), " +
                "    isAvailable BOOLEAN DEFAULT TRUE " +
                ") ";
        return createTableSQL;
    }


    public String createCustomerDetails  () {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS CustomerDetails ( " +
                "    Customer_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "    Name VARCHAR(100), " +
                "    Address VARCHAR(255), " +
                "    Phone_number CHAR(10), " +
                "    NIC VARCHAR(15) UNIQUE" +
                ") ";
        return createTableSQL;
    }

    public String createBookingDetails  () {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS BookingDetails (" +
                "    Booking_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "    Booking_date DATE, " +
                "    Due_date DATE, " +
                "    Car_id INT, " +
                "    Customer_id INT, " +
                "    FOREIGN KEY (Car_id) REFERENCES CarDetails(Car_id), " +
                "    FOREIGN KEY (Customer_id) REFERENCES CustomerDetails(Customer_id) " +
                ") " ;
        return createTableSQL;
    }

    public String createPaymentDetails   () {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS PaymentDetails ( " +
                "    Payment_id INT PRIMARY KEY AUTO_INCREMENT , " +
                "    Booking_id INT , " +
                "    Total_Payment DECIMAL(10, 2), " +
                "    FOREIGN KEY (Booking_id) REFERENCES BookingDetails(Booking_id) " +
                ") ";
        return createTableSQL;
    }


    //Add table details statements
        public String setCarDetails() {
        String insertTableData = "INSERT INTO CarDetails (Brand_Name, Model_Name, Model_Year, Cost) VALUES (?, ?, ?, ?)";
        return insertTableData;
    }

    public String setCustomerDetails () {
        String insertTableData = "INSERT INTO CustomerDetails (Name, Address, Phone_number, NIC) VALUES (?, ?, ?, ?)";

        return insertTableData;
    }
    public String setBookingDetails () {
        String insertTableData = "INSERT INTO BookingDetails (Booking_date, Due_date, Car_id, Customer_id) VALUES (?, ?, ?, ?)";
        return insertTableData;
    }

    public String setPaymentDetails () {
        String insertTableData = "INSERT INTO PaymentDetails (Booking_id, Total_Payment) VALUES (?, ?)";
        return insertTableData;
    }


    // Show Table data queries
        public String showCarDetails() {
            String showDetails = "SELECT * FROM CarDetails WHERE isAvailable = 1";
        return showDetails ;
    }
        public String showCustomerDetails() {
            String showDetails = "SELECT * FROM CustomerDetails";
            return showDetails;
        }
        public String showBookingDetails() {
            String showDetails = "SELECT * FROM BookingDetails";
            return showDetails;
        }

        public String showPaymentDetails() {
            String showDetails = "SELECT * FROM PaymentDetails";
            return showDetails;
        }

        //Chech if CarDetail table already exist or not
    public String checkTableCarDetail() {
        String checkTable = "SELECT 1 FROM information_schema.tables WHERE table_schema = ? AND table_name = ? LIMIT 1";
        return checkTable;
    }

        //Table clear queries.
        public String clearCarDetails() {
            String clearCarDetails = "DELETE FROM CarDetails";
        return clearCarDetails;
        }

        public String clearBookingDetails() {
            String clearBookingDetails = "DELETE FROM BookingDetails";
        return clearBookingDetails;
        }

        public String clearCustomerDetails() {
            String clearBookingDetails = "DELETE FROM CustomerDetails";
        return clearBookingDetails;
        }

        //update cars

        public String updateCars() {
            String updateCars = "UPDATE CarDetails SET isAvailable = 0 WHERE Car_id = ? AND isAvailable = 1";

            return updateCars;
        }


    public String generateReport() {
        String report = "SELECT " +
                "    CarDetails.Brand_Name AS Car_Brand, " +
                "    CarDetails.Model_Name AS Car_Model, " +
                "    CustomerDetails.Name AS Customer_Name, " +
                "    PaymentDetails.Total_Payment AS Payment_Amount, " +
                "    BookingDetails.Due_date AS Due_Date, " +
                " CustomerDetails.Phone_number AS number " +
                "FROM " +
                "BookingDetails " +
                "JOIN " +
                "CarDetails ON BookingDetails.Car_id = CarDetails.Car_id " +
                "JOIN " +
                "CustomerDetails ON BookingDetails.Customer_id = CustomerDetails.Customer_id " +
                "JOIN " +
                "PaymentDetails ON BookingDetails.Booking_id = PaymentDetails.Booking_id;";
        return report;
    }

    // getters

    public String getCustomerIdQuery() {

        return "SELECT Customer_id FROM CustomerDetails WHERE NIC = ?";
    }

    public String getCarRent() {
        return "SELECT Cost FROM CarDetails WHERE Car_id = ?";
    }

    public String getBookingId() {
        return "SELECT Booking_id FROM BookingDetails WHERE Car_id = ?";
    }

}
