package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {
	private static Properties properties;

    static {

        properties = new Properties();

        try {

            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir")
                            + "/src/test/resources/chromeConfig2.properties");

            properties.load(fis);

        } catch (IOException e) {

            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    public static String getProperty(String key) {

        return properties.getProperty(key);

    }
}
