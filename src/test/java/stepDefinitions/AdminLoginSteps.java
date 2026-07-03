package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.restassured.response.Response;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.services.AuthService;
import org.testng.Assert;

public class AdminLoginSteps {

    AuthService authService;
    Response response;

    @Given("the authentication API is available")
    public void the_authentication_api_is_available() {
        authService = new AuthService();
    }

    @When("I submit a login request with username {string} and password {string}")
    public void i_submit_a_login_request(String username, String password) {
        LoginUser payload = new LoginUser(username, password);
        response = authService.login(payload);
    }

    @Then("the response status code should be {string}")
    public void the_response_status_code_should_be(String expectedStatusCode) {
        if (response.getStatusCode() != 200) {
            System.out.println("Response Body: " + response.getBody().asString());
        }
        Assert.assertEquals(response.getStatusCode(), Integer.valueOf(expectedStatusCode), "Status Code Mismatch!");
    }

    @And("the response should contain a valid JWT token")
    public void the_response_should_contain_a_valid_jwt_token() {
        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Token was not found in response!");
        Assert.assertFalse(token.isEmpty(), "Token is empty!");
    }

}