package com.automation.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.automation.qa.utils.Utilities;

public class Base {
	public WebDriver driver; 
	public Properties prop;
	public Properties dataProp;
	
	
	public Base() { //create a constructor- looks like a method but no return type
		prop = new Properties(); 
		File src = new File(System.getProperty("user.dir") + "/src/main/java/com/automation/qa/properties/config.properties");	
		
		dataProp = new Properties();
		File dataPropFile = new File(System.getProperty("user.dir") + "/src/main/java/com/automation/qa/testdata/TestData.properties");
		
		
		try {
		FileInputStream dataFis = new FileInputStream(dataPropFile);
		dataProp.load(dataFis);
		}catch(Throwable t) {
			t.printStackTrace();
		}
		
		try {
		FileInputStream fis = new FileInputStream(src);
		prop.load(fis);
		}catch (Exception e) {
		e.printStackTrace();
		}
		
	}
	
	
	public WebDriver openBrowserLaunchApp(String browserName) {
				
		if(browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();	
		} else if (browserName.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("The supported browsers are Edge, Firefox and Chrome");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIMEOUT));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
		driver.get("https://automationteststore.com/index.php?rt=account/login");		
		driver.get(prop.getProperty("url"));
		
		return driver;
	}
}
