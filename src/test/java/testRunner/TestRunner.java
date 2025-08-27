package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
 
@CucumberOptions(
    features = ".//features",
    glue = {"stepDefinition", "hooks"},
    plugin = {"pretty", "html:target/cucumber-reports.html",
    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
    
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
 
    private static ThreadLocal<String> browserName = new ThreadLocal<>();
 
    @Parameters("browser")
    @BeforeClass
    public void setBrowser(String browser) {
        browserName.set(browser);
    }
    
    public static String getBrowserName() {
        return browserName.get();
    }
}