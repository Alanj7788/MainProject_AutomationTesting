package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.configReader;

public class DriverFactory {

    private static final Logger logger = LogManager.getLogger(DriverFactory.class);
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver initializeDriver(String browser) {
        logger.info("Initializing browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver.set(new ChromeDriver());
            logger.info("Chrome browser launched successfully");

        } else if (browser.equalsIgnoreCase("edge")) {
            String edgePath = configReader.get("edgeDriverPath");
            System.setProperty("webdriver.edge.driver", edgePath);
            driver.set(new EdgeDriver());
            logger.info("Edge browser launched successfully");

        } else {
            logger.error("Unsupported browser: " + browser);
            throw new RuntimeException("Unsupported browser: " + browser);
        }

        return getDriver();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            logger.info("Quitting browser session");
            getDriver().quit();
            driver.remove();
        } else {
            logger.warn("Attempted to quit driver, but it was null");
        }
    }
}
