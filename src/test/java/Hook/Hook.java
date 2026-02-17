package Hook;

import config.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook {

    @Before
    public void setup() throws Exception {
        System.out.println("Before Hook Running..");
        DriverFactory.initializeDriver();
    }

    @After
    public void tearDown() {
        if (DriverFactory.driver != null) {
            DriverFactory.driver.quit();
        }
    }

}

