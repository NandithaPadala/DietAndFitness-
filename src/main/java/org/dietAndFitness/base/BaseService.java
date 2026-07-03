package org.dietAndFitness.base;

import io.restassured.RestAssured;
import org.dietAndFitness.util.ConfigReader;

public class BaseService {

    public static void setupBaseApi(){
        RestAssured.baseURI = ConfigReader.getProperty("backend.url");
        System.out.println("Backend URL is getting fetched :" + RestAssured.baseURI);
        RestAssured.useRelaxedHTTPSValidation();
    }

}
