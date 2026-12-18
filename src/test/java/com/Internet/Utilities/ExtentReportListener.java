package com.Internet.Utilities;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.Internet.TestBase.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportListener implements ITestListener, ISuiteListener {

	private static final String REPORT_FOLDER = "./Reports/";
	private static final String REPORT_NAME = "ExtentReport.html";

	private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	private static final ExtentReports extent = initializeReport();

	// Initialize ExtentReports only once
	private static ExtentReports initializeReport() {

		try {
			Path reportPath = Paths.get(REPORT_FOLDER);
			Files.createDirectories(reportPath);
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath.resolve(REPORT_NAME).toString());
			sparkReporter.config().setDocumentTitle("Playwright Automation Test Results");
			sparkReporter.config().setReportName("Automation Execution Report");
			ExtentReports extentReports = new ExtentReports();
			extentReports.attachReporter(sparkReporter);
			extentReports.setSystemInfo("Automation Tool", "Playwright");
			extentReports.setSystemInfo("Language", "Java");
			extentReports.setSystemInfo("Test Framework", "TestNG");

			return extentReports;

		} catch (Exception e) {
			throw new RuntimeException("Unable to initialize ExtentReports", e);
		}
	}

	@Override
	public void onStart(ISuite suite) {
		System.out.println("Test Suite Started: " + suite.getName());
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Test Suite Finished: " + suite.getName());

		// Flush only once after the complete suite
		extent.flush();
	}

	@Override
	public void onTestStart(ITestResult result) 
	{
		String methodName = result.getMethod().getMethodName();
		String className = result.getTestClass().getRealClass().getSimpleName();
		ExtentTest extentTest = extent.createTest(methodName, result.getMethod().getDescription());
		extentTest.assignCategory(className);

		// Assign TestNG groups as report categories
		for (String group : result.getMethod().getGroups()) 
		{
			extentTest.assignCategory(group);
		}
		test.set(extentTest);
		test.get().log(Status.INFO, "Test started: " + methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		if (test.get() != null) {
			test.get().pass("Test passed successfully.");
			long duration = result.getEndMillis() - result.getStartMillis();
			test.get().info("Execution time: " + duration + " ms");
		}
		test.remove();
	}

	
	@Override
	public void onTestFailure(ITestResult result) {
		if (test.get() == null) {
			return;
		}

		test.get().fail(result.getThrowable());

		// TestNG invokes onTestFailure before @AfterMethod, so the Page is still open.
		try {
			String screenshotPath = BaseClass.takeScreenshot(result.getMethod().getMethodName());
			Path imagePath = Paths.get(REPORT_FOLDER).resolve(screenshotPath).normalize();

			if (Files.exists(imagePath) && Files.size(imagePath) > 0) 
			{
				test.get().fail("Failure Screenshot", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
				System.out.println("Screenshot file exists: " + imagePath.toAbsolutePath());
				System.out.println("Failure screenshot attached: " + screenshotPath);
			} else {
				test.get().warning("Screenshot file was not created or is empty: " + imagePath.toAbsolutePath());
			}
		} catch (Exception e) {
			test.get().warning("Screenshot capture/attachment failed: " + e.getMessage());
			e.printStackTrace();
		}

		test.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		if (test.get() != null) 
		{
			test.get().skip("Test skipped.");
			if (result.getThrowable() != null) 
			{
				test.get().skip(result.getThrowable());
			}
		}
		test.remove();
	}

	
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) 
	{
		if (test.get() != null) 
		{
			test.get().warning("Test failed within success percentage.");
		}
		test.remove();
	}

	
	@Override
	public void onStart(ITestContext context) 
	{
		System.out.println("Starting TestNG test: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) 
	{
		System.out.println("Finished TestNG test: " + context.getName());
	}
}