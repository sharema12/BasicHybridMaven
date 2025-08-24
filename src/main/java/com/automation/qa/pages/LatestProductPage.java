package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LatestProductPage {
	WebDriver driver;
	
	public LatestProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Page Objects ------
	@FindBy(xpath = "//a[@class='cart']")
	WebElement addToCartBtn;
		
	
	//Action Methods ------
	public void clickOnAddToCart() {
		addToCartBtn.click();
	
	}

}
