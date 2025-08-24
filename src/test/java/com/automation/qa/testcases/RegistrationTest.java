package com.automation.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.qa.base.Base;
import com.automation.qa.pages.LoginPage;
import com.automation.qa.pages.MyAccountPage;
import com.automation.qa.pages.RegistrationPage;
import com.automation.qa.utils.Utilities;

public class RegistrationTest extends Base {
	
	//Declare global variables:
	public WebDriver driver; 
	LoginPage loginPage;
	RegistrationPage registrationPage;
	
	public RegistrationTest() {
		super();
	}
	
	@AfterMethod 
	public void tearDown() {
		driver.quit(); 
	}
	
	@BeforeMethod 
	public void setUp() {
		driver = openBrowserLaunchApp(prop.getProperty("browserName"));
	}
	
	//This test is failing most of the time. I need to find out the cause.
	
	@Test (priority = 1)
	public void registerWithMandatoryFields() {
		
		//Click on 'Continue' button:
		loginPage = new LoginPage(driver); //make an object of LoginPage
		loginPage.clickOnContinueBtn(); //calling the method 
		
		registrationPage = new RegistrationPage(driver);
		
		//First Name:
		registrationPage.insertFirstName(dataProp.getProperty("firstName"));		
		//Entering your last name:
		registrationPage.insertLastName(dataProp.getProperty("lastName"));	
		//Email:
		registrationPage.insertEmail(Utilities.randomString() +"@gmail.com"); //Dynamic value
		//Address1:
		registrationPage.insertAddress1(dataProp.getProperty("address1"));		
		//City:
		registrationPage.insertCity(dataProp.getProperty("city"));				
		//Country: Dropdown
		registrationPage.selectCountry("223");		
		//Region/ State: Dropdown
		registrationPage.selectState("3655");		
		//Zipcode:
		registrationPage.insertPostCode(dataProp.getProperty("zipCode"));
		//Login Username:
		registrationPage.insertLoginName(Utilities.randomString()); //dynamic
		//Password:
		registrationPage.insertPassWord(dataProp.getProperty("password"));
		//Confirm password:
		registrationPage.confirmPassWord(dataProp.getProperty("password"));
		//Agree to privacy policy:
		registrationPage.clickOnPrivacyPolicy();
		//Continue:
		registrationPage.clickOnContinueButton();

		//Success Text from the new landing page:
		MyAccountPage myAccountPage = new MyAccountPage(driver); //make an object of MyAccountPage
		Assert.assertTrue(myAccountPage.successDisplayStatus());
	}
	
	@Test (priority = 2)
	public void registerWithAllFields() {
		
		//Click on 'Continue' button:
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
				
		//Entering your first name:
		driver.findElement(By.name("firstname")).sendKeys(dataProp.getProperty("firstName"));
		//Entering your last name:
		driver.findElement(By.name("lastname")).sendKeys(dataProp.getProperty("lastName"));
		//Email:
		driver.findElement(By.id("AccountFrm_email")).sendKeys(Utilities.randomString() + dataProp.getProperty("mailDomain")); //dynamic
	  
		//Telephone:
		driver.findElement(By.name("telephone")).sendKeys(dataProp.getProperty("telephone"));
		//Fax:
		driver.findElement(By.name("fax")).sendKeys(dataProp.getProperty("fax"));
		//Company:
		driver.findElement(By.name("company")).sendKeys(dataProp.getProperty("company"));

		
		//Address 1:
		driver.findElement(By.id("AccountFrm_address_1")).sendKeys(dataProp.getProperty("address1"));

		//Address line 2:
		driver.findElement(By.name("address_2")).sendKeys(dataProp.getProperty("address2"));
		
		//City:
		driver.findElement(By.name("city")).sendKeys(dataProp.getProperty("city"));
				
		//Country: Dropdown bar
		driver.findElement(By.name("country_id")).click();
		WebElement countryDropdown = driver.findElement(By.xpath("//select[@name='country_id']"));
		Select countrySelect = new Select(countryDropdown);
		countrySelect.selectByValue("223");
				
		//Region/ State: It is a dropdown bar
		driver.findElement(By.name("zone_id")).click(); //Click to reveal dropdown list
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='zone_id']"));
		Select select = new Select(dropdown); //import Select class and create an object out of it
		select.selectByValue("3655");
				
		//Zipcode:
		driver.findElement(By.name("postcode")).sendKeys(dataProp.getProperty("zipCode"));
				
		//Login Name:
		driver.findElement(By.name("loginname")).sendKeys(Utilities.randomString()); //dynamic values
		//Password:
		driver.findElement(By.name("password")).sendKeys(dataProp.getProperty("password"));
		//Confirm password:
		driver.findElement(By.name("confirm")).sendKeys(dataProp.getProperty("password"));
				
		//Newsletter:
		driver.findElement(By.id("AccountFrm_newsletter1")).click();
		
		//Agree to privacy policy:
		driver.findElement(By.name("agree")).click();
				
		//Continue:
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
				
		//Adding Explicit wait:
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Utilities.EXPLICIT_WAIT_TIME));	
				
		//Success Message:
		WebElement successText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='maintext']")));
		Assert.assertTrue(successText.isDisplayed());
	}
	
	@Test (priority = 3)
	public void registerWithUsedEmail() {
		
		//Click on 'Continue' button:
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
				
		//Entering your first name:
		driver.findElement(By.name("firstname")).sendKeys("Jason");
		//Entering your last name:
		driver.findElement(By.name("lastname")).sendKeys("Todd");
		
		//Email: ******************** Add a used email: should result in an error message
		//Error: E-mail address is already registered!
		driver.findElement(By.id("AccountFrm_email")).sendKeys(prop.getProperty("userEmail")); //bruce@wayneenterprises.com
	
		//Telephone:
		driver.findElement(By.name("telephone")).sendKeys("1234567890");
		//Fax:
		driver.findElement(By.name("fax")).sendKeys("1234567890");
		//Company:
		driver.findElement(By.name("company")).sendKeys("Wayne Enterprises");

		
		//Address 1:
		driver.findElement(By.id("AccountFrm_address_1")).sendKeys("1458 Kane Street");

		//Address line 2:
		driver.findElement(By.name("address_2")).sendKeys("Kensington");
		
		//City:
		driver.findElement(By.name("city")).sendKeys("Gotham City");
				
		//Country: Dropdown bar
		driver.findElement(By.name("country_id")).click();
		WebElement countryDropdown = driver.findElement(By.xpath("//select[@name='country_id']"));
		Select countrySelect = new Select(countryDropdown);
		countrySelect.selectByValue("223");
				
		//Region/ State: It is a dropdown bar
		driver.findElement(By.name("zone_id")).click(); //Click to reveal dropdown list
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='zone_id']"));
		Select select = new Select(dropdown); //import Select class and create an object out of it
		select.selectByValue("3655");
				
		//Zipcode:
		driver.findElement(By.name("postcode")).sendKeys("10012");
				
		//Login Name:
		driver.findElement(By.name("loginname")).sendKeys(Utilities.randomString()); //dynamic values
		//Password:
		driver.findElement(By.name("password")).sendKeys("robin");
		//Confirm password:
		driver.findElement(By.name("confirm")).sendKeys("robin");
				
		//Newsletter:
		driver.findElement(By.id("AccountFrm_newsletter1")).click();
		
		//Agree to privacy policy:
		driver.findElement(By.name("agree")).click();
				
		//Continue:
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
				
		//Adding Explicit wait:
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));	
				
		//Error Message: E-mail is already registered!
		WebElement successText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-error alert-danger']")));
//		WebElement successText = driver.findElement(By.xpath("//div[@class='alert alert-error alert-danger']"));
		Assert.assertTrue(successText.isDisplayed());
	}
		
	@Test (priority = 4)
	public void registerWithEmptyFields() {
		
		//Click on 'Continue' button:
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
		
		//Click on Continue of registration button with empty fields:
		driver.findElement(By.xpath("//button[@title='Continue']")).click();

		//Privacy Policy Error:
		String privacyError = driver.findElement(By.xpath("//div[@class='alert alert-error alert-danger']")).getText();
		String expectedPrivacyError = "Error: You must agree to the Privacy Policy!";
		Assert.assertTrue(privacyError.contains(expectedPrivacyError));
				
		//First Name error message:
		String firstNameError = driver.findElement(By.xpath("//span[contains(text(), \"First Name\")]")).getText();
		String expectedFirstNameError = "First Name must be between 1 and 32 characters!";
		Assert.assertEquals(firstNameError, expectedFirstNameError, "First name error did not match.");
		
		//Last Name error message:
		String lastNameError = driver.findElement(By.xpath("//span[contains(text(), \"Last Name\")]")).getText();
		String expectedLastNameError = "Last Name must be between 1 and 32 characters!";
		Assert.assertEquals(lastNameError, expectedLastNameError, "Last name error did not match.");
		
		//Email Address error message:
		String emailError = driver.findElement(By.xpath("//span[contains(text(), 'Email Address')]")).getText();
		String expectedEmailError = "Email Address does not appear to be valid!";
		Assert.assertEquals(emailError, expectedEmailError, "Email error did not match.");
		
		//Address 1 error message:
		String address1Error = driver.findElement(By.xpath("//span[contains(text(), 'Address 1')]")).getText();
		String expectedAddress1Error = "Address 1 must be between 3 and 128 characters!";
		Assert.assertEquals(address1Error, expectedAddress1Error, "Address line 1 did not match.");
		
		//City Error message:
		String cityError = driver.findElement(By.xpath("//span[contains(text(), 'City must')]")).getText();
		String expectedCityError = "City must be between 3 and 128 characters!";
		Assert.assertEquals(cityError, expectedCityError, "City did not match.");

		//Region/ State Error message:
		String stateError = driver.findElement(By.xpath("//span[contains(text(), 'Please select')]")).getText();
		String expectedStateError = "Please select a region / state!";
		Assert.assertEquals(stateError, expectedStateError, "Region/ State did not match.");
		
		//Zip code error message:
		String zipError = driver.findElement(By.xpath("//span[contains(text(), 'Zip/postal')]")).getText();
		String expectedZipError = "Zip/postal code must be between 3 and 10 characters!";
		Assert.assertEquals(zipError, expectedZipError, "Zip code did not match.");
		
		//Login Name error message:
		String loginNameError = driver.findElement(By.xpath("//span[contains(text(), 'Login name')]")).getText();
		String expectedLoginNameError = "Login name must be alphanumeric only and between 5 and 64 characters!";
		Assert.assertEquals(loginNameError, expectedLoginNameError, "Login name did not match.");
		
		//Password error message:
		String passwordError = driver.findElement(By.xpath("//span[contains(text(), 'Password')]")).getText();
		String expectedPasswordError = "Password must be between 4 and 20 characters!";
		Assert.assertEquals(passwordError, expectedPasswordError, "Password did not match.");
		
		
	}
	
}



	
	
	


