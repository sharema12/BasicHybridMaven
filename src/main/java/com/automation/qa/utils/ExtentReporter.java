package com.automation.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	
	public static ExtentReports generateExtentReport() {
		ExtentReports extent = new ExtentReports();
		File extentReportFile = new File(System.getProperty("user.dir") + "/test-output/ExtentReports/extentReport.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportFile);
	
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setReportName("Ecommerce Test Report");
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setTimeStampFormat("dd/MM/YYYY hh:mm:ss");
		
		extent.attachReporter(sparkReporter);
		
		//Setting the system info:
		extent.setSystemInfo("Operating System", System.getProperty("os.name"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		
		//Create an object of Properties class:
		Properties prop = new Properties();
		File propertiesFile = new File(System.getProperty("user.dir") + "/src/main/java/com/automation/qa/properties/config.properties");
		
		try {
		FileInputStream fis = new FileInputStream("");
		prop.load(fis);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		//From config.properties:
		extent.setSystemInfo("Application Url", prop.getProperty("url"));
		extent.setSystemInfo("Browser name", prop.getProperty("browserName"));
		extent.setSystemInfo("Email", prop.getProperty("userEmail"));
		extent.setSystemInfo("Password", prop.getProperty("validPassword"));
		
		return extent;

	}

}
