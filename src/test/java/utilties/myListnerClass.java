package utilties;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class myListnerClass extends screenShot implements ITestListener {
    protected WebDriver driver;

    public void onStart(ITestResult result) {
        System.out.println("test execution is start...");

    }

    public void onTestStart(ITestResult result) {
        System.out.println("test start...");
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("test passed...");
    }

    public void onTestFailure(ITestResult result) {
        String testName = result.getName(); // Failed test method name
        System.out.println("❌ Test Failed: " + testName);

        if (driver != null) {
            String path = screenShot.takeScreenshot(driver, testName);
            System.out.println("📸 Screenshot saved at: " + path);
        }


    }

    public void onTestSkipped(ITestResult result) {
        System.out.println("test skipped...");
    }

    public void onFinish(ITestResult result) {
        System.out.println("test execution is completed...");
    }
}
