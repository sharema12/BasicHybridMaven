package com.automation.qa.listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.automation.qa.utils.ExtentReporter;
import com.automation.qa.utils.Utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ProjectListeners implements ITestListener {
	//Declare global variables in class level:
	ExtentReports extentReports; 
	ExtentTest extentTest;
	
	@Override
	public void onStart(ITestContext context) {
		extentReports = ExtentReporter.generateExtentReport();
		System.out.println("Test suite is starting....");
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getName();
		extentTest = extentReports.createTest(testName);
		extentTest.log(Status.INFO, testName + " test is starting.");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getName();
		extentTest.log(Status.PASS, testName + " test has successfully passed.");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getName();
		extentTest.log(Status.FAIL, testName + " test failed.");
		extentTest.log(Status.INFO, result.getThrowable().getMessage());
		System.out.println("Screenshot captured on failure.");
		
		WebDriver driver = null;
		
		try {
			driver = (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			e.printStackTrace();
		}
		
		String screenshotPath = Utilities.captureScreenshot(driver, testName);
		extentTest.addScreenCaptureFromPath(screenshotPath);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getName();
		extentTest.log(Status.SKIP, testName + " test got skipped.");
		extentTest.log(Status.INFO, result.getThrowable());
		}

	@Override
	public void onFinish(ITestContext context) {
		extentReports.flush();
		String pathOfExtentReport = System.getProperty("user.dir") + "/test-output/ExtentReports/extentReport.html";
		File extentReportFile = new File(pathOfExtentReport);
		
		try {
			Desktop.getDesktop().browse(extentReportFile.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
