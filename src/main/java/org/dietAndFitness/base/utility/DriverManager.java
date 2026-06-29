package org.dietAndFitness.base.utility;

import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    protected static WebDriver driver;

    public static WebDriver setDriver(String dr){
        switch(dr.toLowerCase()) {
            case "chrome":
                return setChromeDriver();
            case "edge":
                return setEdgeDriver();
            case "firefox":
                return setFireFoxDriver();
            default:
                throw new InvalidArgumentException("Does not support " + dr + " browser");
        }
    }

    private static WebDriver setChromeDriver() {
        driver = new ChromeDriver();
        return driver;
    }

    private static WebDriver setEdgeDriver() {
        driver = new EdgeDriver();
        return driver;
    }

    private static WebDriver setFireFoxDriver() {
        driver = new FirefoxDriver();
        return driver;
    }



}
