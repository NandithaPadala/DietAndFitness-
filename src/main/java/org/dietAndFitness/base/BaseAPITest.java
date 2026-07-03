package org.dietAndFitness.base;

import org.testng.annotations.BeforeMethod;

public class BaseAPITest {

    //handles REST Assured, logging, and global API configuration.
    @BeforeMethod
    public static void globalApiSetup(){
        BaseService.setupBaseApi();
    }
}
