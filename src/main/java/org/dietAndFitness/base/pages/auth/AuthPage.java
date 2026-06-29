package org.dietAndFitness.base.pages.auth;

import org.dietAndFitness.base.pages.BasePage;
import org.dietAndFitness.base.pages.user.UserDashboardPage;
import org.dietAndFitness.base.pages.user.UserPage;
import org.dietAndFitness.base.utility.WaitUtility;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.models.RegisterUser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;

public class AuthPage extends BasePage {

    private final By usernameInput = By.xpath("//input[@name='username']");
    private final By passwordInput = By.xpath("//input[@name='password']");
    private final By submitBtn = By.xpath("//button[@type='submit']");

    public AuthPage(WebDriver driver){
        super(driver);
    }

    public UserPage userLogin(LoginUser user){

        WaitUtility.explicitWaitForVisibity(usernameInput,10);
        type(usernameInput, user.getUsername());

        WaitUtility.explicitWaitForVisibity(passwordInput,10);
        type(passwordInput, user.getPassword());

        click(submitBtn);
        return new UserPage(driver);
    }

    public void userRegister(RegisterUser user){

    }
}
