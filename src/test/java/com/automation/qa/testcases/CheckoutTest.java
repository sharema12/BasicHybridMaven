package com.automation.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.qa.base.Base;
import com.automation.qa.pages.BooksPage;
import com.automation.qa.pages.ConfirmationPage;
import com.automation.qa.pages.FragrancePage;
import com.automation.qa.pages.HomePage;
import com.automation.qa.pages.LatestProductPage;
import com.automation.qa.pages.LoginPage;
import com.automation.qa.pages.ShoppingCartPage;

public class CheckoutTest extends Base { 
	
	public WebDriver driver; 
	
	LoginPage loginPage;
	HomePage homePage;
	BooksPage booksPage;
	LatestProductPage latestProductPage;
	ShoppingCartPage shoppingCartPage;
	ConfirmationPage confirmationPage;
	FragrancePage fragrancePage;
	
	public CheckoutTest() {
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
	
	@Test (priority = 1)
	public void validateCheckoutWithOneBook() { 
		
	//Login Page ------
		loginPage = new LoginPage(driver);
		loginPage.completeLogin(prop.getProperty("validName"), prop.getProperty("validPassword"));
	
	//Homepage ------
		homePage = new HomePage(driver);
		//Click on 'Books' tab:
		homePage.clickOnBookTab();
		
	//Books page ------
		booksPage = new BooksPage(driver);
		//click on Paperback
		booksPage.clickOnPaperback();	
		//Click on Miracle Book:
		booksPage.clickOnMiracleMorningBook();
		
	//Latest Products Page ------
		latestProductPage = new LatestProductPage(driver);
		//Click on 'Add to Cart' button:
		latestProductPage.clickOnAddToCart();
		
	//Shopping Cart Page -------
		shoppingCartPage = new ShoppingCartPage(driver);
		//Click on checkout button:
		shoppingCartPage.clickOnCheckoutButton();
		
	//Confirmation Page ------
		confirmationPage = new ConfirmationPage(driver);
		//Click on 'Confirm Order':
		confirmationPage.clickOnConfirmOrderButton();
				
		//Confirmation Message:
		String actualConfirmationMessage = confirmationPage.getConfirmation();
		String expectedConfirmationMessage = "CHECKOUT CONFIRMATION";
		Assert.assertEquals(actualConfirmationMessage, expectedConfirmationMessage, "Order was not confirmed!");
	}
	
	
	@Test(priority = 2)
	public void validateCheckoutFragrance() {
		
	//Login Page ------
		loginPage = new LoginPage(driver);
		loginPage.completeLogin(prop.getProperty("validName"), prop.getProperty("validPassword"));
	
	//Homepage ------
		homePage = new HomePage(driver);
		//Click on Fragrance tab:
		homePage.clickOnFragranceTab();

	//Fragrance Page ----
		fragrancePage = new FragrancePage(driver);
		//On Fragance Page: Click on 'Men'
		fragrancePage.clickOnMensFragrance();		
		//Click on $88 BVLGARI Fragrance:
		fragrancePage.clickOnBvlgariFragrance();
		
	//Latest Products Page ------
		latestProductPage = new LatestProductPage(driver);
		//Click on 'Add to Cart'
		latestProductPage.clickOnAddToCart();
		
	//Shopping Cart Page ------
		shoppingCartPage = new ShoppingCartPage(driver);
		//Click on Checkout button:
		shoppingCartPage.clickOnCheckoutButton();

	//Confirmation Page ------	
		confirmationPage = new ConfirmationPage(driver);
		//Click on Confirm Order:
		confirmationPage.clickOnConfirmOrderButton();
		
		//Confirmation Message:
		String actualConfirmationMessage = confirmationPage.getConfirmation();
		String expectedConfirmationMessage = "CHECKOUT CONFIRMATION";
		Assert.assertEquals(actualConfirmationMessage, expectedConfirmationMessage, "Order was not confirmed!");	
	}
	
	@Test (priority = 3, dependsOnMethods = {"validateCheckoutFragrance", "validateCheckoutWithOneBook"})
	public void validateCheckoutMakeup() {
		driver.findElement(By.name("loginname")).sendKeys(prop.getProperty("validName"));
		driver.findElement(By.name("password")).sendKeys(prop.getProperty("validPassword"));
		driver.findElement(By.xpath("//button[@title='Login']")).click();
	
	//My Account Page ------
		
		//Click on Makeup tab:
		driver.findElement(By.xpath("(//a[contains(text(),'Makeup')])[2]")).click();
		
		//On Makeup Page: Click on 'Face'
		driver.findElement(By.xpath("(//a[contains(text(),'Face')])[4]")).click();
		
		//Click on 'Oil Free Powder Blush':
		driver.findElement(By.xpath("(//a[contains(text(),'Delicate Oil-Free Powder Blush')])[2]")).click();
		
	//On the Latest Products Page ------
		
		//Click on 'Add to Cart'
		driver.findElement(By.xpath("//a[@class='cart']")).click();

		//Click on Checkout button:
		driver.findElement(By.id("cart_checkout1")).click();
		
	//Confirmation Page ------	
		
		//Click on Confirm Order:
		driver.findElement(By.xpath("//button[@title='Confirm Order']")).click();
		
		//Order Processing Page:
		String actualConfirmMessage = driver.findElement(By.xpath("//span[@class='maintext']")).getText();
		String expectedConfirmMessage = "CHECKOUT CONFIRMATION";
		Assert.assertEquals(actualConfirmMessage, expectedConfirmMessage, "Order was not confirmed!");			
	}
	

}
