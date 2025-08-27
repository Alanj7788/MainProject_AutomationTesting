package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.HondaBikesPage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;;
public class HondaBikesSteps {
    WebDriver driver;
    WebDriverWait wait;
    private HondaBikesPage hondaBikesPage;

    @Given("open zigwheels site")
    public void openSite() {
        driver = DriverFactory.getDriver(); 
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.zigwheels.com/");

        hondaBikesPage = new HondaBikesPage(); // ✅ Now safe to instantiate
    }

    @When("I click on the \"New Bikes\" section")
    public void clickNewBikes() {
        hondaBikesPage.navigateToNewBikes();
    }

    @When("I click on the \"Upcoming\" bikes section")
    public void clickUpcomingBikes() {
        hondaBikesPage.navigateToUpcomingBikes();
    }

    @When("I click on \"All Upcoming Bikes\"")
    public void clickAllUpcomingBike() {
        hondaBikesPage.clickAllUpcomingBikes();
    }

    @When("I click on \"Honda\" bikes")
    public void clickHondaBikes() {
        hondaBikesPage.clickHondaFilter();
    }

    @Then("I should see the details of all bikes \\(name,price,expected launch date) priced less than {int}")
    public void priceLessThan(Integer priceLimit) {
        hondaBikesPage.displayBikesUnder(priceLimit);
    }
}
