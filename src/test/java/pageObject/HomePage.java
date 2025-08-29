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
 
public class HomePage  {
	WebDriver driver;
    WebDriverWait wait;
    public HomePage() {
        this.driver = DriverFactory.getDriver(); // ✅ Use DriverFactory to get the driver
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='NEWS & REVIEWS']")
    private WebElement home;
    public void checkHomePage() {
          if(!home.getText().equals("NEWS & REVIEWS")) {
        	  Assert.assertTrue(false);
          }
    }
}
