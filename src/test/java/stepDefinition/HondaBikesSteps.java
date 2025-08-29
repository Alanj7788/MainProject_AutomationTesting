package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.HondaBikesPage;
import pageObject.HomePage;
import utilities.ExcelWriter; // ✅ Added for Apache POI integration

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HondaBikesSteps {

    private static final Logger logger = LogManager.getLogger(HondaBikesSteps.class);

    WebDriver driver;
    WebDriverWait wait;
    private HondaBikesPage hondaBikesPage;
    HomePage h = new HomePage();

    @Given("verify it is home page")
    public void openSite() {
        logger.info("Verifying home page");
        h.checkHomePage();
        logger.info("Verified Home Page Successfully");
        hondaBikesPage = new HondaBikesPage(); 
    }

    @When("I click on the \"New Bikes\" section")
    public void clickNewBikes() {
        logger.info("Clicking on 'New Bikes' section");
        hondaBikesPage.navigateToNewBikes();
    }

    @When("I click on the \"Upcoming\" bikes section")
    public void clickUpcomingBikes() {
        logger.info("Clicking on 'Upcoming Bikes' section");
        hondaBikesPage.navigateToUpcomingBikes();
    }

    @When("I click on \"All Upcoming Bikes\"")
    public void clickAllUpcomingBike() {
        logger.info("Clicking on 'All Upcoming Bikes'");
        hondaBikesPage.clickAllUpcomingBikes();
    }

    @When("I click on \"Honda\" bikes")
    public void clickHondaBikes() {
        logger.info("Clicking on 'Honda' bikes filter");
        hondaBikesPage.clickHondaFilter();
    }

    @Then("I should see the details of all bikes \\(name,price,expected launch date) priced less than {int}")
    public void priceLessThan(Integer priceLimit) {
        logger.info("Displaying bikes priced under ₹" + priceLimit);
        hondaBikesPage.displayBikesUnder(priceLimit);

        // ✅ Optional debug output for Excel content
        ExcelWriter.MainDetails.get().forEach(arr -> logger.info("Excel Entry: " + String.join(" | ", arr)));
    }
}
