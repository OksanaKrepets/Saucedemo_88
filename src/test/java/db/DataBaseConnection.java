package db;

import utils.PropertyReader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                PropertyReader.getProperty("db.url"),
                PropertyReader.getProperty("db.user"),
                PropertyReader.getProperty("db.password"));
    }
}
