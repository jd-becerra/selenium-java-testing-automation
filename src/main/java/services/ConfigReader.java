package services;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


/**
 * Utility class responsible for loading and providing access to
 * environment-specific configuration properties.
 *
 * The configuration file is selected based on the "env" system property.
 * If no environment is specified, the default environment is "dev".
 */
public class ConfigReader {
    private static final Properties properties;

    /**
     * Static initialization block that loads configuration properties
     * when the class is first loaded.
     */
    static {
        String env = System.getProperty("env", "dev");
        try (InputStream input =
                 new FileInputStream("src/main/resources/config/" + env + ".properties")) {
            properties = new Properties();
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file");
        }
    }

    /**
     *  Retrieves a configuration value for the specified key.
     *
     * @param key String representation of key to search for
     * @return Value of key in config file
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }
}
