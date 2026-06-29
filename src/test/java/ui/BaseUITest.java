package ui;

import api.BaseAPITest;
import org.dietAndFitness.base.utility.ConfigReader;
import org.dietAndFitness.base.utility.DriverManager;
import org.dietAndFitness.services.BaseService;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseUITest {

//    Handles browsers, windows sizes, Selenium drivers

    protected WebDriver driver;
    protected String baseURL = ConfigReader.getProperty("base.url");

    @BeforeClass
    public void setup(){
        driver = DriverManager.setDriver(ConfigReader.getProperty("browser"));
        System.out.println("Driver Initialized.........");
        driver.get(baseURL);
    }

    @AfterClass
    public void tearDown(){
//        driver.quit();
        System.out.println("Driver is Quitting..........");
    }

    public void refresh(){
        driver.navigate().refresh();
    }
}
