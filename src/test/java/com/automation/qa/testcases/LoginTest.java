package com.automation.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automation.qa.base.Base;
import com.automation.qa.pages.LoginPage;
import com.automation.qa.utils.Utilities;

public class LoginTest extends Base { //Creating a parent/child relationship between both classes.
	
	public WebDriver driver; //declare this variable so it can work in tearDown() method
	LoginPage loginPage;
	
	public LoginTest() {
		super();
	} 
	
	//1. Valid username and Password:
	@Test (priority = 1, dataProvider="LoginData")
	public void validateLoginWithValidCredentials(String name, String password) {
		
		LoginPage loginPage = new LoginPage(driver); //Created an obj of LoginPage
		loginPage.insertLoginName(name);
		loginPage.insertPassword(password);
		loginPage.clickLoginBtn();
		String expectedTitle = " My Account";
		String actualTitle = driver.getTitle();  
		Assert.assertNotEquals(actualTitle, expectedTitle, "Login was unsuccessful!");
	}
	
	@DataProvider(name="LoginData")
	public Object[][] supplyTestData() {
		Object[][] data = Utilities.getDataFromExcel("Login");
		return data;
	}
	
	//2. Invalid username and password:
	@Test (priority = 2)
	public void validateLoginWithInvalidCredentials() {

		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(Utilities.randomString()); //called the randomString method to generate random string
		loginPage.insertPassword(dataProp.getProperty("invalidPassword"));
		loginPage.clickLoginBtn();
						
		//Error Message:
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}
	
	//3. Valid username with invalid Password:
	@Test (priority = 3)
	public void validateLoginWithValidNameInvalidPassword() {
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(prop.getProperty("validName"));
		loginPage.insertPassword(dataProp.getProperty("invalidPassword"));
		loginPage.clickLoginBtn();
				
		//Error Message:
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}
	
	//4. Invalid username with valid password:
	@Test (priority = 4)
	public void validateLoginWithInvalidNameValidPassword() {
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(dataProp.getProperty("invalidName"));
		loginPage.insertPassword(prop.getProperty("validPassword"));
		loginPage.clickLoginBtn();
		
		//Error Message:
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}
	
	//5. No credentials:
	@Test (priority = 5)
	public void validateLoginWithoutCredentials() {
		
		//Enter empty string in sendkeys:
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName("");
		loginPage.insertPassword("");
		loginPage.clickLoginBtn();
				
		//Error Message:
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}
	
	@AfterMethod //You write it once and can use it everytime after every method runs
	public void tearDown() {
		driver.quit();  
	}
	
	@BeforeMethod
	public void setUp() {
		driver = openBrowserLaunchApp(prop.getProperty("browserName"));		
	}
	
		public String randomString () {
		int randomValue = (int) (Math.random()*10000);
		return "AB_" + randomValue;
	}

}
