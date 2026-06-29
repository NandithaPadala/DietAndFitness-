package hybridTests;

import api.BaseAPITest;
import org.testng.annotations.BeforeClass;
import ui.BaseUITest;

public class HybridBaseTest extends BaseUITest{

    @BeforeClass
    public static void hybridSetup(){
        BaseAPITest.globalApiSetup();
    }
}
