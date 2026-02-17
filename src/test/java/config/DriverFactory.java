package config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class DriverFactory {

    public static WebDriver driver;

    public static WebDriver initializeDriver() throws Exception {

        Properties prop = new Properties();

        InputStream input = DriverFactory.class
                .getClassLoader()
                .getResourceAsStream("sauce.properties");

        if (input == null) {
            throw new RuntimeException("sauce.properties not found in classpath");
        }

        prop.load(input);

        String username = prop.getProperty("username");
        String accessKey = prop.getProperty("accessKey");

        if (username == null || accessKey == null) {
            throw new RuntimeException("Username or AccessKey missing in sauce.properties");
        }

        // Browser Options
        ChromeOptions options = new ChromeOptions();
        options.setPlatformName("Windows 11");
        options.setBrowserVersion("latest");

        // Sauce Options (W3C compliant)
        Map<String, Object> sauceOptions = new HashMap<>();
        sauceOptions.put("username", username);
        sauceOptions.put("accessKey", accessKey);
        sauceOptions.put("name", "Cucumber Sauce Test");
        sauceOptions.put("build", "Build-1");

        // IMPORTANT: Put everything inside sauce:options
        options.setCapability("sauce:options", sauceOptions);

        System.out.println("Sauce Session Starting...");
        System.out.println("Username: " + username);

        URL url = new URL("https://ondemand.eu-central-1.saucelabs.com/wd/hub");

        driver = new RemoteWebDriver(url, options);

        return driver;
    }
}
