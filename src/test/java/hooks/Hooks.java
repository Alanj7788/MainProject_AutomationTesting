package hooks;

import factory.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import testRunner.TestRunner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utilities.ExcelWriter;
import utilities.configReader;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);
    WebDriver driver;
    private static ThreadLocal<String> sheetName = new ThreadLocal<>();

    @Before
    public void navigateToHomePage(Scenario scenario) {
        if (sheetName.get() == null) {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            sheetName.set("Test_Run_" + timeStamp);
            logger.info("Excel sheet name set for this thread: {}", sheetName.get());
        }

        String browser = TestRunner.getBrowserName();
        if (browser == null) {
            browser = configReader.get("browser");
        }

        scenario.attach("Browser: " + browser, "text/plain", "Browser Info");
        logger.info("Setting up driver for browser: {} in thread: {}", browser, Thread.currentThread().getId());

        DriverFactory.initializeDriver(browser);
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.get(configReader.get("baseUrl"));
        logger.info("Navigated to homepage");
    }

    @After
    public void teardown(Scenario scenario) {
    	
        String browser = TestRunner.getBrowserName();
        String scenarioName = scenario.getName();
       
        String scenarioStatus = scenario.getStatus().toString();
        String sheet = sheetName.get();

        String outputPath = configReader.get("excelOutputPath");
        String fileName = outputPath + "ScenarioResults_" + browser + ".xlsx";

        List<String[]> details = ExcelWriter.MainDetails.get();

        String result;
        if (details.isEmpty()) {
            result = "null";
        } else {
            StringBuilder sb = new StringBuilder();
            for (String[] detail : details) {
                sb.append(String.join(",", detail)).append("\n");
            }
            result = sb.toString().trim();
        }

        String message = scenarioName + " - " + scenarioStatus + " - " + result;
        ExcelWriter.writeMessage(message, fileName, sheet);
        details.clear();

        logger.info("Written scenario result to Excel: {}", message);
        logger.info("Quitting browser session");
        DriverFactory.quitDriver();
    }
}
