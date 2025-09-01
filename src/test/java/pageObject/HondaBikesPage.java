package pageObject;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

public class HondaBikesPage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public HondaBikesPage() {
        this.driver = DriverFactory.getDriver();
        int timeout = Integer.parseInt(configReader.get("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='NEW BIKES']")
    private WebElement newBikesMenu;

    @FindBy(xpath = "//li[text()='Upcoming']")
    private WebElement upcomingBikesMenu;

    @FindBy(xpath = "//a[@title='All Upcoming Bikes']")
    private WebElement allUpcomingList;

    @FindBy(xpath = "//a[@title='All Popular Bikes']")
    private WebElement popularBikes;

    @FindBy(xpath = "//a[text()='Honda']")
    private WebElement hondaFilter;

    @FindBy(xpath = "//ul[@id='modelList']/li")
    private List<WebElement> bikeElements;

    public void navigateToNewBikes() {
        actions.moveToElement(newBikesMenu).click().perform();
    }

    public void navigateToUpcomingBikes() {
        actions.moveToElement(upcomingBikesMenu).click().perform();
    }

    public void clickAllUpcomingBikes() {
        try {
            Thread.sleep(3000);
            actions.moveToElement(allUpcomingList).click().perform();
        } catch (Exception e) {
            actions.moveToElement(popularBikes).click().perform();
            actions.moveToElement(allUpcomingList).click().perform();
        }
    }

    public void clickHondaFilter() {
        actions.moveToElement(hondaFilter).click().perform();
    }

    public void displayBikesUnderConfiguredLimit() {
        double priceLimit = Double.parseDouble(configReader.get("bikePriceLimit"));
        displayBikesUnder(priceLimit);
    }

    public void displayBikesUnder(double priceLimit) {
        boolean found = false;

        System.out.println("Upcoming Honda bikes under ₹" + String.format("%.2f", priceLimit / 100000) + " Lakh:");

        for (WebElement bikeElement : bikeElements) {
            String bikeName = bikeElement.findElement(By.cssSelector(".lnk-hvr.block.of-hid.h-height.txt-ulne")).getText();
            String bikePriceStr = bikeElement.findElement(By.cssSelector(".b.fnt-15")).getText();
            String launchDate = bikeElement.findElement(By.cssSelector(".clr-try.fnt-14")).getText();

            Pattern pricePattern = Pattern.compile("Rs\\.\\s*([\\d,.]+)\\s*(Lakh)?");
            Matcher matcher = pricePattern.matcher(bikePriceStr);

            if (matcher.find()) {
                String priceText = matcher.group(1).replace(",", "").trim();
                String unit = matcher.group(2);
                double price;

                if (unit != null && unit.equalsIgnoreCase("Lakh")) {
                    price = Double.parseDouble(priceText) * 100000;
                } else {
                    price = Double.parseDouble(priceText);
                }

                if (price < priceLimit) {
                    System.out.println("\nBike Name: " + bikeName);
                    System.out.println("Price: " + bikePriceStr);
                    System.out.println("Launch Date: " + launchDate);
                    found = true;

                    ExcelWriter.MainDetails.get().add(new String[]{bikeName, bikePriceStr, launchDate});
                }
            }
        }

        if (!found) {
            System.out.println("No Honda bikes found under ₹" + String.format("%.2f", priceLimit / 100000) + " Lakh.");
            ExcelWriter.MainDetails.get().add(new String[]{"Empty"});
        }

        ExcelWriter.MainDetails.get().forEach(arr -> System.out.println("debug: " + String.join(" | ", arr)));
    }
}
