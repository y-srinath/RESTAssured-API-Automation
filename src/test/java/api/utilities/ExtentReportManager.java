package api.utilities;

// Extent Reports 5.x

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;

    @Override
    public void onStart(ITestContext testContext) {

        // Generate timestamp
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
                .format(new Date());

        repName = "Test-Report-" + timeStamp + ".html";

        // Specify report location
        String reportPath = System.getProperty("user.dir")
                + "/Reports/";

        new File(reportPath).mkdirs();

        sparkReporter = new ExtentSparkReporter(
                reportPath + repName);

        // Report configuration
        sparkReporter.config().setDocumentTitle(
                "RestAssuredAutomationProject");

        sparkReporter.config().setReportName(
                "Pet Store Users API");

        sparkReporter.config().setTheme(Theme.DARK);

        // Initialize Extent Reports
        extent = new ExtentReports();

        extent.attachReporter(sparkReporter);

        // System information
        extent.setSystemInfo("Application", "Pet Store Users API");

        extent.setSystemInfo("Operating System",
                System.getProperty("os.name"));

        extent.setSystemInfo("User Name",
                System.getProperty("user.name"));

        extent.setSystemInfo("Environment", "QA");

        extent.setSystemInfo("Testing Tool", "REST Assured");

        extent.setSystemInfo("Framework", "TestNG");
    }

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getTestClass().getName()
                + "." + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test Failed");

        test.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        // A skipped test may not have reached onTestStart()
        test = extent.createTest(
                result.getTestClass().getName()
                + "." + result.getMethod().getMethodName());

        test.log(Status.SKIP, "Test Skipped");

        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext testContext) {

        extent.flush();
    }
}