package stepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pageObject.UsedCarsPage;
import factory.DriverFactory;

public class UsedCarsSteps {
    WebDriver driver;
    WebDriverWait wait;
    private UsedCarsPage usedCarsPage;
    @Given("the user is on the ZigWheels homepage")
    public void the_user_is_on_the_zig_wheels_homepage() {
        driver = DriverFactory.getDriver(); 
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.zigwheels.com/");
        
        usedCarsPage = new UsedCarsPage(driver); // ✅ Pass driver explicitly
    }

    
    @When("the user hovers over {string} and clicks on {string}")
    public void the_user_hovers_over_and_clicks_on(String hoverMenu, String clickLink) {
        usedCarsPage.navigateToUsedCars();
    }
    
    @When("selects {string} from the used car cities")
    public void selects_from_the_used_car_cities(String location) {
        usedCarsPage.selectLocation(location);
    }
    
    @Then("the used cars list for Chennai is printed to the console")
    public void the_names_of_the_cars_are_printed_to_the_console() {
        List<String> popularModels = usedCarsPage.getPopularModels();
        System.out.println("Popular Used Car Models in Chennai:");
        for (String model : popularModels) {
            System.out.println(model);
        }
    }
}