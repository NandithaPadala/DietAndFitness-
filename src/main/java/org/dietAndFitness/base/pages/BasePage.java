package org.dietAndFitness.base.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {

    private final By loginBtn = By.xpath("//a[normalize-space()='Login']");
    private final By registerBtn = By.xpath("//a[normalize-space()='']");

    protected WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver = driver;
    }

    public void click(By locator){
        driver.findElement(locator).click();
    }

    public void type(By locator, String value){
        driver.findElement(locator).sendKeys(value);
    }

    public void clickLogin(){
        click(loginBtn);
    }

//    public void clickRegister(){
//       click();
//    }


}
