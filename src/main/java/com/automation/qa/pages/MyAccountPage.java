package com.automation.qa.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage {
	WebDriver driver;
	
	public MyAccountPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Web Elements ------
	@FindBy(xpath = "//span[@class='maintext']")
	WebElement successText;
	
	//Action Method -------
	public boolean successDisplayStatus() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));	
		WebElement successtext = wait.until(ExpectedConditions.visibilityOf(successText));
		return successtext.isDisplayed();
	}
	
}
