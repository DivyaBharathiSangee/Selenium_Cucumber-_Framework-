package stepDefinitions;

import io.cucumber.java.en.*;
import Models.LoginData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginData loginData;

    @Given("the user is on the login page")
    public void user_is_on_login_page() {
        driver.get("https://hrms.utwebapps.com/login"); // Use your actual login URL
    }

    @When("the user logs in with username {string} and password {string}")
    public void user_logs_in_with_credentials(String username, String password) {
    	loginData.login(username, password);
    }

    @Then("the user should see the homepage")
    public void user_should_see_homepage() {
        boolean isDisplayed = driver.findElement(By.id("welcomeText")).isDisplayed(); // adjust to your page
        assert isDisplayed;
    }
}

