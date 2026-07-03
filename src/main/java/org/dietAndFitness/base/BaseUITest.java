package org.dietAndFitness.base;

import org.dietAndFitness.util.ConfigReader;
import org.dietAndFitness.util.DriverManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseUITest {

//    Handles browsers, windows sizes, Selenium drivers
    @BeforeClass
    public void setup(){
        DriverManager.setDriver(ConfigReader.getProperty("browser"));
        System.out.println("Driver Initialized.........");
        String baseURL = ConfigReader.getProperty("base.url");
        DriverManager.getDriver().get(baseURL);
    }

    @AfterClass
    public void tearDown(){
        DriverManager.quitDriver();
        System.out.println("Driver is Quitting..........");
    }

    public void refresh(){
        DriverManager.getDriver().navigate().refresh();
    }
}
