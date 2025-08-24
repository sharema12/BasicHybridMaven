package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FragrancePage {
	WebDriver driver;
	
	public FragrancePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Objects ------
	@FindBy(xpath = "(//a[contains(text(),'Men')])[4]")
	WebElement mensFragrance;
	
	@FindBy(xpath = "(//a[text()='Pour Homme Eau de Toilette'])[2]")
	WebElement bvlgariFrag;
	
	
	//Action Methods -------
	public void clickOnMensFragrance() {
		mensFragrance.click();
	}
	
	public void clickOnBvlgariFragrance() {
		bvlgariFrag.click();
	}

}
