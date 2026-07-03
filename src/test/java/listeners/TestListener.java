package listeners;

import org.dietAndFitness.util.DriverManager;
import org.testng.ITestListener;
import org.testng.ITestResult;
import util.ExtentReportManager;
import util.ScreenshotUtil;

public class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getTest().pass("Test Passed Successfully!");
    }

    // This triggers automatically if ANY Assertion fails or an Exception is thrown
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.getTest().fail("Test Failed!");
        ExtentReportManager.getTest().fail(result.getThrowable());

        try {
//            String base64Screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BASE64);
//
//            ExtentManager.getTest().fail("Screenshot of the UI at point of failure:",
//                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            String screenshotPath = ScreenshotUtil.captureScreenShot(DriverManager.getDriver(), result.getMethod().getMethodName());
            ExtentReportManager.getTest().fail("Screenshot of the UI at point of failure:").addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            ExtentReportManager.getTest().info("Could not attach screenshot: " + e.getMessage());
        }

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().skip("Test was Skipped.");
        ExtentReportManager.getTest().skip(result.getThrowable());
    }
}