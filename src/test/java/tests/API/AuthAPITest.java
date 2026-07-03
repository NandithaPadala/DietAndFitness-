package tests.API;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.dietAndFitness.base.BaseAPITest;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.services.AuthService;
import org.testng.Assert;
import org.testng.annotations.Test;
import providers.TestDataSource;

public class AuthAPITest extends BaseAPITest {
    AuthService authService;

    @Test(dataProvider = "validAdminData", dataProviderClass = TestDataSource.class)
    public void testValidAdminLogin(LoginUser user){

        printData(user);

        authService = new AuthService();
        Response res = authService.login(user);

        JsonPath json = res.then().extract().jsonPath();
        String responseToken = json.get("token");
        System.out.println("Token : "+responseToken);
        Assert.assertEquals(res.getStatusCode(), 200, "API is down!");
        Assert.assertFalse(responseToken.isEmpty());
        Assert.assertEquals(json.getString("role"), "ADMIN");
        Assert.assertNotNull(responseToken, "Token should not be null");
    }

    private void printData(LoginUser user) {
        System.out.println(user.getUsername() + " : " + user.getPassword());
    }

    @Test(dataProvider = "validUserData", dataProviderClass = TestDataSource.class)
    public void testValidUserLogin(LoginUser user){

        printData(user);

        authService = new AuthService();
        Response res = authService.login(user);

        JsonPath json = res.then().extract().jsonPath();
        String responseToken = json.get("token");

        Assert.assertEquals(res.getStatusCode(), 200, "API is down!");
        Assert.assertFalse(responseToken.isEmpty());
        Assert.assertEquals(json.getString("role"), "USER");
        Assert.assertNotNull(responseToken, "Token should not be null");
    }

    @Test(dataProvider = "invalidUserData", dataProviderClass = TestDataSource.class)
    public void testInValidUserLogin(LoginUser user){

        printData(user);

        authService = new AuthService();
        Response res = authService.login(user);

        Assert.assertEquals(res.getStatusCode(), 401, "API is down!");
    }

    @Test(dataProvider = "invalidAdminData", dataProviderClass = TestDataSource.class)
    public void testInValidAdminLogin(LoginUser user){

        printData(user);

        authService = new AuthService();
        Response res = authService.login(user);

        Assert.assertEquals(res.getStatusCode(),400,"Missing required data");
        Assert.assertEquals(res.getStatusCode(), 401, "API is down!");
    }
}
