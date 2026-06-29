package api;

import org.dietAndFitness.services.BaseService;
import org.testng.annotations.BeforeSuite;

public class BaseAPITest {

    //handles REST Assured, logging, and global API configuration.

    @BeforeSuite
    public static  void globalApiSetup(){
        BaseService.setupBaseApi();
    }
}
