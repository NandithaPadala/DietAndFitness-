package org.dietAndFitness.pages.user;

import org.dietAndFitness.base.BasePage;
import org.dietAndFitness.util.WaitUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserDashboardPage extends BasePage {

    private final By greetingLocator = By.cssSelector(".greeting .gradient-text");

    public UserDashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardVisible(){
        return WaitUtility.explicitWaitForVisibity(greetingLocator,50).isDisplayed();
    }

}
