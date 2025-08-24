package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BooksPage {
	WebDriver driver;
	
	public BooksPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Objects ------
	@FindBy(xpath = "//a[text()='Paperback']")
	WebElement paperBack;
	
	@FindBy(xpath = "//a[@class='prdocutname' and text()='The Miracle Morning: The Not-So-Obvious Secret Guaranteed to Transform Your Life']")
	WebElement miracleMorningBook;
	
	
	
	//Action Methods ------
	public void clickOnPaperback() {
		paperBack.click();
	}
	
	public void clickOnMiracleMorningBook() {
		miracleMorningBook.click();
	}

}
