package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.LoginPage;
import factory.DriverFactory;
public class LoginSteps {
    WebDriver driver;
    WebDriverWait wait;
    private LoginPage login;

    @Given("the user navigates to the ZigWheels website")
    public void navigateToSite() {
        driver = DriverFactory.getDriver(); 
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.zigwheels.com/");
        
        login = new LoginPage(); // ✅ Now safe to instantiate
    }

    @When("the user clicks on the Login button")
    public void clickLogin() {
        login.clickLoginButton();
    }

    @When("selects Login with Google")
    public void clickLoginWithGoogle() throws InterruptedException {
        Thread.sleep(3000);
        login.clickGoogleButton();
    }

    @When("enters email {string}")
    public void enterEmail(String email) throws InterruptedException {
        Thread.sleep(3000);
        login.enterEmail(email);
    }

    @When("click on next Button")
    public void clickNext() throws InterruptedException {
        Thread.sleep(3000);
        login.clickNextButton();
    }

    @Then("an error message should be displayed")
    public void errorMessageDisplay() throws Throwable {
        Thread.sleep(3000);
        System.out.println("Error Message: " + login.errorMessage());
    }
}
