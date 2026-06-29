package org.dietAndFitness.base.utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties PROP = new Properties();

    // Static initializer block: Runs exactly once when the class is loaded
    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("CRITICAL: Unable to find config.properties in src/test/resources");
            }
            PROP.load(input);
        } catch (IOException ex) {
            throw new RuntimeException("CRITICAL: Failed to load configuration", ex);
        }
    }


    public static String getProperty(String key) {
        String value = PROP.getProperty(key);

        // DEBUG: Print all keys found in the file
//        System.out.println("DEBUG: Looking for key: " + key);
//        System.out.println("DEBUG: Value found: " + value);
//        System.out.println("DEBUG: All keys in file: " + PROP.keySet());

        if (value == null || value.isEmpty()) {
            throw new RuntimeException("Property '" + key + "' is missing or empty!");
        }
        return value;
    }
}