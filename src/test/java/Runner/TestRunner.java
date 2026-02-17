package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/FeatureFiles/Login.feature",
        glue = {"stepdefinitions", "Hook"},
        plugin = {"pretty"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}

