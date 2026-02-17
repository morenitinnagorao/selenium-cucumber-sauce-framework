package stepdefinitions;

import config.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class LoginStep {

    @Given("user opens Google website")
    public void openGoogle(){
        DriverFactory.driver.get("https://www.google.com");
    }

    @Then("page title should contain Google")
    public void verifyTitle(){
        String title = DriverFactory.driver.getTitle();
        Assert.assertTrue(title.contains("Google"));
    }
}
