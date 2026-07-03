package providers;

import util.ExcelReader;
import org.dietAndFitness.models.LoginUser;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class TestDataSource {

    @DataProvider(name = "validAdminData")
    public Object[][] getValidAdminData() throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/Separated_LoginData.xlsx";
        Object[][] rawData = ExcelReader.readExcelData(filePath, "Admin_ValidLogin");
        return methodFormat(rawData);
    }

    @DataProvider(name = "validUserData")
    public Object[][] getValidUserData() throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/Separated_LoginData.xlsx";
        Object[][] rawData = ExcelReader.readExcelData(filePath, "User_ValidLogin");
        return methodFormat(rawData);
    }

    @DataProvider(name = "invalidUserData")
    public Object[][] getInValidUserData() throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/Separated_LoginData.xlsx";
        Object[][] rawData = ExcelReader.readExcelData(filePath, "User_InvalidLogin");
        return methodFormat(rawData);
    }

    @DataProvider(name = "invalidAdminData")
    public Object[][] getInvalidAdminData() throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/Separated_LoginData.xlsx";
        Object[][] rawData =  ExcelReader.readExcelData(filePath, "Admin_InvalidLogin");
        return methodFormat(rawData);
    }

    private Object[][] methodFormat(Object[][] rawData) {
        Object[][] pojoData = new Object[rawData.length][1];
        for (int i = 0; i < rawData.length; i++) {
            String user = (String) rawData[i][1];
            String pass = (String) rawData[i][2];

            pojoData[i][0] = new LoginUser(user, pass);
        }
        return pojoData;
    }

}
