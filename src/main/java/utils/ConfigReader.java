
package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

    public class ConfigReader {

        private static Properties prop;

        public static void loadConfig(String filePath) {
            try (FileInputStream fis = new FileInputStream(filePath)) {
                prop = new Properties();
                prop.load(fis);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public static String getProperty(String key) {
            return prop.getProperty(key);
        }
    }
