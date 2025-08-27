package org.framework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static Properties properties;

    public static void loadProperties() {
        if (properties == null) {
            properties = new Properties();
            try (FileInputStream fileInputStream = new FileInputStream("src/test/resources/config.properties")) {
                properties.load(fileInputStream);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String getProperty(String key) {
        if (properties == null) {
            loadProperties();
        }
        return properties.getProperty(key);
    }
}
