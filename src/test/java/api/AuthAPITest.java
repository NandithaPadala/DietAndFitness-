package api;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.services.AuthService;
import org.testng.Assert;
import org.testng.annotations.Test;
import providers.TestDataSource;

public class AuthAPITest extends BaseAPITest{
    AuthService authService;

    @Test(dataProvider = "adminCreds", dataProviderClass = TestDataSource.class)
    public void testValidAdminLogin(LoginUser user){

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

    @Test(dataProvider = "userCreds", dataProviderClass = TestDataSource.class)
    public void testValidUserLogin(LoginUser user){

        authService = new AuthService();
        Response res = authService.login(user);

        JsonPath json = res.then().extract().jsonPath();
        String responseToken = json.get("token");

        Assert.assertEquals(res.getStatusCode(), 200, "API is down!");
        Assert.assertFalse(responseToken.isEmpty());
        Assert.assertEquals(json.getString("role"), "USER");
        Assert.assertNotNull(responseToken, "Token should not be null");
    }
}
