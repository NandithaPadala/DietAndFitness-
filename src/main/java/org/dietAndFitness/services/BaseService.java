package org.dietAndFitness.services;

import io.restassured.RestAssured;
import org.dietAndFitness.base.utility.ConfigReader;
import org.testng.annotations.BeforeSuite;

public class BaseService {


    public static void setupBaseApi(){
        RestAssured.baseURI = ConfigReader.getProperty("backend.url");
        RestAssured.useRelaxedHTTPSValidation();
    }

}
