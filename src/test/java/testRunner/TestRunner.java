package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utilities.configReader;

@CucumberOptions(
	    features = ".//features",
	    glue = {"stepDefinition", "hooks"},
	    plugin = {
	        "pretty",
	        "html:target/cucumber-reports.html",
	        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	    },
	    monochrome = true
	)

public class TestRunner extends AbstractTestNGCucumberTests {

    private static final Logger logger = LogManager.getLogger(TestRunner.class);
    private static ThreadLocal<String> browserName = new ThreadLocal<>();

    @Parameters("browser")
    @BeforeClass
    public void setBrowser(String browser) {
        if (browser == null || browser.isEmpty()) {
            browser = configReader.get("browser");
        }
        browserName.set(browser);
        logger.info("Browser set for execution: {}", browser);
    }

    public static String getBrowserName() {
        return browserName.get();
    }
}
