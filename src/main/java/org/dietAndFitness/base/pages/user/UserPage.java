package org.dietAndFitness.base.pages.user;

import org.dietAndFitness.base.pages.BasePage;
import org.dietAndFitness.base.utility.WaitUtility;
import org.dietAndFitness.services.UserService;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserPage extends BasePage {

    private final By navDashboard = By.xpath("//a[@routerlink='/dashboard']");
    private final By navHistory = By.xpath("//a[@routerlink='/history']");
    private final By navProfile = By.xpath("//a[@routerLink='/profile']");
    private final By logoutBtn = By.cssSelector(".btn-logout");

    public UserPage(WebDriver driver){
        super(driver);
    }

    public UserDashboardPage clickDashboard(){
        click(navDashboard);
        return new UserDashboardPage(driver);
    }

    public UserHistoryPage clickHistory(){
        click(navHistory);
        return new UserHistoryPage(driver);
    }

    public UserProfilePage clickProfile(){
        click(navProfile);
        return new UserProfilePage(driver);
    }

    public void logout(){
        click(logoutBtn);
    }

}
