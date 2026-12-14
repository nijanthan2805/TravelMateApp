
package com.hexaware.travelmate.util;

import java.io.InputStream;
import java.util.Properties;

public class PropertyUtil {

    public static Properties loadProperties() {

        Properties properties = new Properties();

        try (InputStream input = PropertyUtil.class
                .getClassLoader()
                .getResourceAsStream("settings.properties")) {

            if (input == null) {
                throw new RuntimeException("Settings file not found");
            }

            properties.load(input);
            return properties;

        } catch (Exception e) {
            throw new RuntimeException("Unable to load properties", e);
        }
    }

    public static String getPropertyString(Properties properties) {

        String hostname = properties.getProperty("hostname");
        String port = properties.getProperty("port");
        String database = properties.getProperty("database");

        return "jdbc:mysql://" + hostname + ":" + port + "/" + database;
    }
}
