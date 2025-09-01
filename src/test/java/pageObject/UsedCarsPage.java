package pageObject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;
import utilities.ExcelWriter;
import utilities.configReader;

public class UsedCarsPage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public UsedCarsPage() {
        this.driver = DriverFactory.getDriver();
        int timeout = Integer.parseInt(configReader.get("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='MORE']")
    private WebElement moreMenu;

    @FindBy(xpath = "//a[text()='Used Cars']")
    private WebElement usedCarsLink;

    @FindBy(xpath = "//a[@data-track-label='Car-name']")
    private List<WebElement> popularModelElements;

    public void navigateToUsedCars() {
        actions.moveToElement(moreMenu).perform();
        usedCarsLink.click();
    }

    public void selectConfiguredLocation() {
        String location = configReader.get("usedCarsLocation");
        driver.findElement(By.xpath("//a[text()='" + location + " ']")).click();
    }

    public List<String> getPopularModels() {
        List<String> popularModels = new ArrayList<>();

        for (int i = 1; i <= popularModelElements.size(); i++) {
            try {
                WebElement e = driver.findElement(By.xpath("(//a[@data-track-label='Car-name'])[" + i + "]"));
                String modelName = e.getText();
                popularModels.add(modelName);
                ExcelWriter.MainDetails.get().add(new String[]{modelName});
            } catch (Exception e) {
                i--; // retry if element not found
            }
        }

        return popularModels;
    }
}
