package hybridTests;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.services.AuthService;
import org.dietAndFitness.util.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import providers.TestDataSource;

public class HybridDashboardTest extends  HybridBaseTest{

    String authToken;

    @Test(dataProvider = "validAdminData", dataProviderClass = TestDataSource.class)
    public void apiTokenInjection(LoginUser user){
        AuthService auth = new AuthService();

        // Step 1 : Log into the application using credentials
        System.out.println("Log in using API");
        Response res = auth.login(user);

        // Step 2 : Get the token from the response
        System.out.println("Get the JWT token");
        // 1. Get the JsonPath object
        JsonPath jsonPath = res.jsonPath();

        // 2. Extract the SPECIFIC field as a String
        authToken = jsonPath.getString("token");
        System.out.println("Token : "+authToken);
        refresh();

        // Step 3 : Inject the JWT Token into the browser's Local Storage using JavaScript
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("window.localStorage.setItem('token', '" + authToken + "');");
        refresh();

        Assert.assertFalse(authToken.isEmpty());
        Assert.assertFalse(authToken.isBlank());
    }

//    @Test(dependsOnMethods = "apiTokenInjection")
//    public void testDashboard(){
//        UserPage user = new UserPage(driver);
//        UserDashboardPage udb = user.clickDashboard();
//
//        Assert.assertTrue(udb.isDashboardVisible());
//    }
}
