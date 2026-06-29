package org.dietAndFitness.base.pages.user;

import org.dietAndFitness.base.pages.BasePage;
import org.dietAndFitness.base.utility.WaitUtility;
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
