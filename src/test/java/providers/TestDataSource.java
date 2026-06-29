package providers;

import org.dietAndFitness.base.utility.ExcelUtility;
import org.dietAndFitness.models.LoginUser;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class TestDataSource {

    @DataProvider(name = "adminCreds")
    public static Object[][] adminValidCredentials(){
        Object data[][] = {
                {new LoginUser("admin", "admin123")}
        };
        return data;
    }

    @DataProvider(name = "userCredentials")
    public Object[][] userCredentials() throws IOException {
        String path = System.getProperty("user.dir") + "/src/test/resources/TestData.xlsx";
        return ExcelUtility.readExcelData(path, "LoginSheet");
    }

//    @DataProvider(name = "userCreds")
//    public static Object[][] userCredentials(){
//        Object data[][] = {
//                {new LoginUser("johndoe", "john@1234")}
//        };
//        return data;
//    }
}
