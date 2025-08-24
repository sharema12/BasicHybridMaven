package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage {
	
	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Page Objects ------
	@FindBy(xpath = "//button[@title='Confirm Order']")
	WebElement confirmOrderBtn;
	
	@FindBy(xpath = "//span[@class='maintext']")
	WebElement confirmationText;
	
	
	
	//Action Methods -------
	public void clickOnConfirmOrderButton() {
		confirmOrderBtn.click();
	}
	
	public String getConfirmation() {
		return confirmationText.getText();
	}

}
