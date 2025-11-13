package test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentManager;
import com.aventstack.extentreports.ExtentReports;

import java.io.File;
import java.io.IOException;
public class TestListener implements ITestListener {

    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        // Initialize the Extent report and configure the report path
        extent = ExtentManager.createInstance("test-output/ExtentReport.html");
        System.out.println("Start of test context: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        // Create a new test in the report using ExtentManager
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentManager.setTest(test);
        test.log(Status.INFO, "Test start: " + result.getMethod().getMethodName());
        System.out.println("Test start: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Mark the test as successful
        ExtentManager.getTest().log(Status.PASS, "The test passed successfully.");
        System.out.println("Test successful: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Mark the test as failed and add the error message
        ExtentManager.getTest().log(Status.FAIL, "The test failed: " + result.getThrowable().getMessage());
        System.out.println("Test failed: " + result.getMethod().getMethodName());

        // Get the screenshot path
        String screenshotPath = captureScreenshot(DriverManager.getDriver(), result.getMethod().getMethodName());

        if (screenshotPath != null) {
            // Add the screenshot to the report
            // We use the path relative to the reports folder
            String relativePath = "screenshots/" + screenshotPath; // Relative path
            ExtentManager.getTest().fail("Screenshot of the error: ",
                    MediaEntityBuilder.createScreenCaptureFromPath(relativePath).build());
        } else {
            ExtentManager.getTest().log(Status.FAIL, "Could not take the screenshot.");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Mark the test as skipped
        ExtentManager.getTest().log(Status.SKIP, "The test was skipped.");
        System.out.println("Test omitted: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        // End the Extent report
        extent.flush();
        System.out.println("End of test context: " + context.getName());
    }

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        // Capture the screen image
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

        // Use a unique identifier to avoid conflicts between parallel tests
        long threadId = Thread.currentThread().getId();
        String uniqueScreenshotName = screenshotName + "_" + threadId;

        // Directory for saving screenshots (make sure it's in the correct path)
        String screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots/" + threadId + "/";
        File screenshotFolder = new File(screenshotDir);

        // Create the directory if it does not exist
        if (!screenshotFolder.exists()) {
            if (!screenshotFolder.mkdirs()) {
                System.err.println("Could not create the directory for screenshots.");
                return null;
            }
        }

        // Create the destination file with the unique name
        File destinationFile = new File(screenshotDir + uniqueScreenshotName + ".png");

        try {
            // Copy the capture file to the destination directory
            FileUtils.copyFile(srcFile, destinationFile);
            System.out.println("Screenshot saved in: " + destinationFile.getAbsolutePath());
            return threadId + "/" + uniqueScreenshotName + ".png"; // Return the relative path
        } catch (IOException e) {
            System.err.println("Error saving screenshot: " + e.getMessage());
            return null;
        }
    }
}