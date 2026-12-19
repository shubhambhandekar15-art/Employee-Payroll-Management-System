package com.employee.util;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.employee.exception.DatabaseException;

public final class DBConnection {

    private static boolean driverLoaded = false;

    private DBConnection() {
    }

    private static void loadDriver() {
        if (!driverLoaded) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
                driverLoaded = true;
            } catch (ClassNotFoundException e) {
                throw new DatabaseException("MySQL JDBC driver not found on classpath. " +
                        "Add mysql-connector-j-x.x.x.jar to your project's build path.", e);
            }
        }
    }

    public static Connection getConnection() {
        loadDriver();
        try {
            return DriverManager.getConnection(Constants.DB_URL, Constants.DB_USER, Constants.DB_PASSWORD);
        } catch (SQLException e) {
            throw new DatabaseException("Unable to connect to database: " + e.getMessage(), e);
        }
    }
}
