package com.tunerequest.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tunerequest.utils.DriverFactory;
import com.tunerequest.utils.ExtentManager;
import com.tunerequest.utils.ScreenshotHelper;
import com.tunerequest.utils.TestLogger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for ExtentReports, Log4j2 logging, and failure screenshots.
 */
public class ExtentTestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> testNode = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return testNode.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        String desc = result.getMethod().getDescription();
        testNode.set(extent.createTest(name, desc != null ? desc : ""));
        TestLogger.info("=== START: " + name + " ===");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String name = result.getMethod().getMethodName();
        testNode.get().log(Status.PASS, "Test passed: " + name);
        TestLogger.info("=== PASS: " + name + " ===");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String name = result.getMethod().getMethodName();
        String screenshotPath = ScreenshotHelper.capture(DriverFactory.getDriver(), name + "_FAIL");
        testNode.get().log(Status.FAIL, "Test failed: " + result.getThrowable());
        if (screenshotPath != null) {
            testNode.get().addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
        }
        TestLogger.error("=== FAIL: " + name + " - " + result.getThrowable() + " ===");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String name = result.getMethod().getMethodName();
        testNode.get().log(Status.SKIP, "Test skipped: " + result.getThrowable());
        TestLogger.info("=== SKIP: " + name + " ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        TestLogger.info("ExtentReport saved to stqa/reports/ExtentReport.html");
    }
}
