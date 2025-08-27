package hooks;

import factory.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import testRunner.TestRunner;
 
public class Hooks {
    WebDriver driver;
 
    @Before
    public void setUp() {
        String browser = TestRunner.getBrowserName();
        if (browser == null) {
            // Default to chrome if the parameter is not set
            browser = "chrome";
        }
        System.out.println("Launching browser: " + browser);
        driver = DriverFactory.initializeDriver(browser);
    }
 
    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}