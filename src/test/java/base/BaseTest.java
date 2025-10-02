


package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.ExcelDataProvider;

public class BaseTest {

        protected WebDriver driver;
        protected ExcelDataProvider excelDataProvider;

        @BeforeClass
        public void setup() {
            ConfigReader.loadConfig("src/test/resources/config.properties");
            String browser = ConfigReader.getProperty("browser");
            driver = DriverFactory.initDriver(browser);
            driver.get(ConfigReader.getProperty("url"));
            excelDataProvider = new ExcelDataProvider();
        }

        @AfterClass
        public void tearDown() {
            DriverFactory.quitDriver();
        }
    }
