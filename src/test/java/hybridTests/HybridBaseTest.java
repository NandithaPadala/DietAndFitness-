package hybridTests;

import org.dietAndFitness.base.BaseAPITest;
import org.testng.annotations.BeforeClass;
import org.dietAndFitness.base.BaseUITest;

public class HybridBaseTest extends BaseUITest{

    @BeforeClass
    public static void hybridSetup(){
        BaseAPITest.globalApiSetup();
    }
}
