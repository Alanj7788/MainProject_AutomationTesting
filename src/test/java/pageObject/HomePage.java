package pageObject;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import factory.DriverFactory;
import utilities.configReader;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage() {
        this.driver = DriverFactory.getDriver();
        int timeout = Integer.parseInt(configReader.get("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='NEWS & REVIEWS']")
    private WebElement home;

    public void checkHomePage() {
        Assert.assertEquals(home.getText(), "NEWS & REVIEWS", "Homepage validation failed");
    }
}
