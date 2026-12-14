
package com.hexaware.travelmate.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {

    public static Connection connection;

    public static Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {

                Properties properties = PropertyUtil.loadProperties();

                String url = PropertyUtil.getPropertyString(properties);
                String username = properties.getProperty("username");
                String password = properties.getProperty("password");

                connection = DriverManager.getConnection(
                        url, username, password
                );

                System.out.println("Database connected successfully!");
            }

        } catch (Exception e) {
            throw new RuntimeException("Database connection failed", e);
        }

        return connection;
    }
}
