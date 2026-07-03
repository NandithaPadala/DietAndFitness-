package util;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testNode = new ThreadLocal<>();

    public static ExtentReports getReporter() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/SparkReport.html");
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Diet & Fitness Test Report");
            spark.config().setReportName("Automation Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Nanditha");
        }
        return extent;
    }

    public static void createTest(String testName) {
        ExtentTest test = getReporter().createTest(testName);
        testNode.set(test);
        getTest();
    }

    public static ExtentTest getTest() {
        return testNode.get();
    }

    public static void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }
}