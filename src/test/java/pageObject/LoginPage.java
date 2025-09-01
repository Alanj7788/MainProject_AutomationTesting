package pageObject;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;
import utilities.configReader;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage() {
        driver = DriverFactory.getDriver();
        int timeout = Integer.parseInt(configReader.get("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@id='forum_login_title_lg']")
    private WebElement loginButton;

    @FindBy(xpath = "//span[normalize-space()='Google']")
    private WebElement googleButton;

    @FindBy(xpath = "//input[@id='identifierId']")
    private WebElement enterMail;

    @FindBy(xpath = "//span[text()='Next']")
    private WebElement nextButton;

    @FindBy(xpath = "//div[@class='yTaH4c']")
    private WebElement error;

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void clickGoogleButton() {
        wait.until(ExpectedConditions.elementToBeClickable(googleButton)).click();
    }

    public void enterEmail(String email) {
        String mainWindow = driver.getWindowHandle();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
            }
        }
        wait.until(ExpectedConditions.visibilityOf(enterMail)).sendKeys(email);
    }

    public void clickNextButton() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
        Thread.sleep(3000);

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String screenshotPath = configReader.get("screenshotPath");
        File target = new File(screenshotPath);
        source.renameTo(target);
    }

    public String errorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(error)).getText();
    }
}
