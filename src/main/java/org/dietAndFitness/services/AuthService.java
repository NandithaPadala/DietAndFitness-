package org.dietAndFitness.services;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.dietAndFitness.base.BaseService;
import org.dietAndFitness.models.LoginUser;
import org.dietAndFitness.models.RegisterUser;

import static io.restassured.RestAssured.given;

public class AuthService extends BaseService {

    public Response login(LoginUser user){
        return given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/login");
    }

    public Response register(RegisterUser registerUser){
        return given()
                .contentType(ContentType.JSON)
                .body(registerUser)
                .when()
                .post("api/auth/register");
    }

}
