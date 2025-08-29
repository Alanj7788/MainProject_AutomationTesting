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
import utilities.ExcelWriter; // ✅ Added for Apache POI integration

public class UsedCarsPage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public UsedCarsPage() {
        driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver); // ✅ Initialize Actions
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

    public void selectLocation(String location) {
        driver.findElement(By.xpath("//a[text()='" + location + " ']")).click();
    }

    public List<String> getPopularModels() {
        List<String> popularModels = new ArrayList<>();
        List<WebElement> l = popularModelElements;

        for (int i = 1; i <= l.size(); i++) {
            try {
                WebElement e = driver.findElement(By.xpath("(//a[@data-track-label='Car-name'])[" + i + "]"));
                popularModels.add(e.getText());
                ExcelWriter.MainDetails.get().add(new String[]{e.getText()}); // ✅ Apache POI write
            } catch (Exception e) {
                i--;
            }
        }

        return popularModels;
    }
}
