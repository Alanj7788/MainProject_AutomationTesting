package stepDefinition;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.HomePage;
import pageObject.UsedCarsPage;
import factory.DriverFactory;
import utilities.ExcelWriter;
import utilities.configReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UsedCarsSteps {

    private static final Logger logger = LogManager.getLogger(UsedCarsSteps.class);

    WebDriver driver;
    WebDriverWait wait;
    HomePage h = new HomePage();
    private UsedCarsPage usedCarsPage;

    @Given("the user is on the ZigWheels homepage")
    public void the_user_is_on_the_zig_wheels_homepage() {
        logger.info("Navigating to ZigWheels homepage");
        h.checkHomePage();
        usedCarsPage = new UsedCarsPage();
        logger.info("UsedCarsPage object initialized");
    }

    @When("the user hovers over {string} and clicks on {string}")
    public void the_user_hovers_over_and_clicks_on(String hoverMenu, String clickLink) {
        logger.info("Hovering over menu: " + hoverMenu + " and clicking on link: " + clickLink);
        usedCarsPage.navigateToUsedCars();
    }

    @When("selects {string} from the used car cities")
    public void selects_from_the_used_car_cities(String locationFromFeature) {
        String configuredLocation = configReader.get("usedCarsLocation");
        if (!locationFromFeature.equalsIgnoreCase(configuredLocation)) {
            logger.warn("Location from feature file (" + locationFromFeature + ") does not match configured location (" + configuredLocation + ")");
        } else {
            logger.info("Location matches config: " + configuredLocation);
        }
        usedCarsPage.selectConfiguredLocation(); // Always uses config value
    }

    @Then("the used cars list for Chennai is printed to the console")
    public void the_names_of_the_cars_are_printed_to_the_console() {
        String location = configReader.get("usedCarsLocation");
        logger.info("Retrieving popular used car models for: " + location);
        List<String> popularModels = usedCarsPage.getPopularModels();
        logger.info("Popular Used Car Models in " + location + ":");
        for (String model : popularModels) {
            System.out.println(model);
            ExcelWriter.MainDetails.get().add(new String[]{model});
        }
    }
}
