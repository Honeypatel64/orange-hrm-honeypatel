package com.orangehrmlive.demo.customerlisteners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.orangehrmlive.demo.utilities.Utility;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomerListeners implements ITestListener {
    public ExtentSparkReporter reporter;
    public ExtentReports reports;
    public static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = reports.createTest(result.getName());

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "TEST CASE PASSES IS " + result.getName());

    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, "TEST CASE FAILED IS " + result.getName());
        test.log(Status.FAIL, "TEST CASE FAILED IS " + result.getThrowable());
        Utility.takeScreenShot(result.getName());
        String screenShotPath = Utility.takeScreenShot(result.getName());
        test.addScreenCaptureFromPath(screenShotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "TEST CASE SKIPPED IS " + result.getName());


    }

    @Override
    public void onStart(ITestContext context) {
        reporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/test-output/extent.html");   // it will set report location
        reporter.config().setDocumentTitle("Automation Report");   // it will set title
        reporter.config().setReportName("Tricentis");   // it will set report name
        reporter.config().setTheme(Theme.DARK);   // it will set the theme of report
        reports = new ExtentReports();
        reports.attachReporter(reporter);

        reports.setSystemInfo("User Name", System.getProperty("user.name"));
        reports.setSystemInfo("Time Zone", System.getProperty("user.timezone"));
        reports.setSystemInfo("Machine", "windows 11" + "64 Bit");
        reports.setSystemInfo("Java Version", "17");
    }

    @Override
    public void onFinish(ITestContext context) {
        reports.flush();
    }

}
