package ui;

import org.dietAndFitness.base.pages.auth.AuthPage;
import org.dietAndFitness.base.pages.user.UserDashboardPage;
import org.dietAndFitness.base.pages.user.UserPage;
import org.dietAndFitness.base.utility.WaitUtility;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.models.RegisterUser;
import org.dietAndFitness.services.AuthService;
import org.testng.Assert;
import org.testng.annotations.Test;
import providers.TestDataSource;

public class AuthUITest extends BaseUITest{

    AuthPage auth;

    @Test(dataProvider = "userCreds", dataProviderClass = TestDataSource.class)
    public void testUIUserLogin(LoginUser user) throws InterruptedException {
        auth = new AuthPage(driver);

        // Step 1 : Traverse to Login Nav link
        auth.clickLogin();
        System.out.println("Clicking on Login Nav Link in Landing Page..");

        // Step 2 : Login into the application
        System.out.println("Filling up the credentials.....");
        UserPage userPage = auth.userLogin(user);
        System.out.println("Logged into the application");

        // Step 3: Check whether the dashboard is displaying or not
        Assert.assertTrue(userPage.clickDashboard().isDashboardVisible(), "The Login Unsuccessful");
        System.out.println("Login Successful....<>-<>");
    }

    public void testUIUserRegister(RegisterUser user){
        auth = new AuthPage(driver);

    }

}
