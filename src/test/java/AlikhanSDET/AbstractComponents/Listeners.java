package AlikhanSDET.AbstractComponents;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import TestComponent.BaseTest;
import resources.ExtentReportsNG;

public class Listeners extends BaseTest implements ITestListener {
	ExtentTest test;
	ExtentReports extent = ExtentReportsNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal();

	@Override
	public void onStart(ITestContext context) {
		// Suite start
	}

	@Override
	public void onFinish(ITestContext context) {
		// Flush report at the end of all tests
		extent.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		// Create a new test in the report for this test method
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test); // Set the test in ThreadLocal for thread safety
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.get().fail(result.getThrowable());
		try {
			// attempt to get the driver instance from the test class that failed
			Object testClass = result.getInstance();
			WebDriver testDriver = ((BaseTest) testClass).driver;
			String screenshotPath = getscreenshot(result.getMethod().getMethodName(), testDriver);
			// attach screenshot to report (safe if path is valid)
			extentTest.get().addScreenCaptureFromPath(screenshotPath);
		} catch (IOException e) {
			e.printStackTrace();
			extentTest.get().info("Failed to capture screenshot: " + e.getMessage());
		} catch (ClassCastException e) {
			// If the test class doesn't extend BaseTest
			extentTest.get().info("Could not get WebDriver from test instance to capture screenshot.");
		}
	
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, "Test skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// Not used
	}
}
