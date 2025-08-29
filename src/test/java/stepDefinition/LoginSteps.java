package stepDefinition;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.HomePage;
import pageObject.LoginPage;
import utilities.ExcelWriter; // ✅ Added for Apache POI integration

public class LoginSteps {

    private static final Logger logger = LogManager.getLogger(LoginSteps.class);

    WebDriver driver = DriverFactory.getDriver();
    WebDriverWait wait;
    private LoginPage login;
    HomePage h = new HomePage();

    @Given("the user navigates to the ZigWheels website")
    public void navigateToSite() {
        logger.info("Navigating to ZigWheels website");
        h.checkHomePage();
        login = new LoginPage(); // ✅ Now safe to instantiate
        logger.info("LoginPage object initialized");
    }

    @When("the user clicks on the Login button")
    public void clickLogin() {
        logger.info("Clicking on Login button");
        login.clickLoginButton();
    }

    @When("selects Login with Google")
    public void clickLoginWithGoogle() throws InterruptedException {
        logger.info("Selecting 'Login with Google'");
        Thread.sleep(3000);
        login.clickGoogleButton();
    }

    @When("enters email {string}")
    public void enterEmail(String email) throws InterruptedException {
        logger.info("Entering email: " + email);
        Thread.sleep(3000);
        login.enterEmail(email);
    }

    @When("click on next Button")
    public void clickNext() throws InterruptedException {
        logger.info("Clicking on Next button");
        login.clickNextButton();
    }

    @Then("an error message should be displayed")
    public void errorMessageDisplay() throws Throwable {
        String error = login.errorMessage();
        logger.info("Error Message displayed: " + error);
        System.out.println("Error Message: " + error);

        // ✅ Apache POI integration: write error to Excel
        ExcelWriter.MainDetails.get().add(new String[]{error});
    }
}
