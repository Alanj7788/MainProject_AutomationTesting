package hooks;

import factory.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import testRunner.TestRunner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);
    WebDriver driver;

    @Before
    public void navigateToHomePage() {
        String browser = TestRunner.getBrowserName();
        if (browser == null) {
            browser = "chrome"; // default fallback
        }

        logger.info("Setting up driver for browser: {} in thread: {}", browser, Thread.currentThread().getId());

        // ✅ Initialize the driver first
        DriverFactory.initializeDriver(browser);
        driver = DriverFactory.getDriver();

        // ✅ Now it's safe to use the driver
        driver.manage().window().maximize();
        driver.get("https://www.zigwheels.com/");
        logger.info("Navigated to ZigWheels homepage");
    }

    @After
    public void teardown() {
        logger.info("Quitting browser session");
        DriverFactory.quitDriver();
    }
}
