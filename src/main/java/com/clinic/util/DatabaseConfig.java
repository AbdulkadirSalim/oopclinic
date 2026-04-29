package com.clinic.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Database configuration utility class
 * Loads database configuration from config.properties file
 */
public class DatabaseConfig {
    private static final String CONFIG_FILE = "src/main/resources/config.properties";
    private static Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (FileInputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
        } catch (IOException e) {
            // Use default values if config file not found
            properties.setProperty("db.url", "jdbc:mysql://localhost:3306/clinic?allowMultiQueries=true");
            properties.setProperty("db.username", "root");
            properties.setProperty("db.password", "");
        }
    }

    public static String getDatabaseUrl() {
        return properties.getProperty("db.url");
    }

    public static String getUsername() {
        return properties.getProperty("db.username");
    }

    public static String getPassword() {
        return properties.getProperty("db.password");
    }

    public static String getDriver() {
        return "com.mysql.cj.jdbc.Driver";
    }
}