package org.dietAndFitness.base.pages.user;

import org.dietAndFitness.base.pages.BasePage;
import org.dietAndFitness.base.utility.WaitUtility;
import org.openqa.selenium.WebDriver;

public class UserHistoryPage extends BasePage {


    public UserHistoryPage(WebDriver driver){
        super(driver);
    }

//    public boolean isHistoryVisible(){
//        return WaitUtility.explicitWaitForVisibity(greetingLocator,10).isDisplayed();
//    }
}
