package hooks;

import org.dietAndFitness.base.BaseAPITest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.dietAndFitness.util.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.dietAndFitness.base.BaseUITest;

public class Hooks {

    @Before("@API")
    public void setupApi() {
        BaseAPITest.globalApiSetup();
    }

    // UI Setup: Runs only for UI-tagged scenarios
    @Before("@UI")
    public void setupUI() {
        new BaseUITest().setup();
    }

    @After("@UI")
    public void tearDownUI(Scenario scenario) {
        if (scenario.isFailed()) {
            // Use DriverManager to safely get the active driver
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        DriverManager.quitDriver(); // Calls quit AND removes ThreadLocal
    }


}