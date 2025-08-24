package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {
	WebDriver driver;
	
	//Constructor ------
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	//Objects or Web Elements ------
	
	//First name:
	@FindBy(name = "firstname")
	WebElement firstName;
	
	//Last Name:
	@FindBy(name = "lastname")
	WebElement lastName;
	
	//Email:
	@FindBy(id = "AccountFrm_email")
	WebElement eMail;
	
	//Address Line 1:
	@FindBy(id = "AccountFrm_address_1")
	WebElement address_1;
	
	//City:
	@FindBy(name = "city")
	WebElement cityField;
	
	//Country:
	@FindBy(name = "country_id")
	WebElement countryId;
	
	//Country Dropdown:
	@FindBy(xpath = "//select[@name='country_id']")
	WebElement countryDropdown;
	
	//Region/ State:
	@FindBy(name = "zone_id")
	WebElement stateId;
	
	//State Dropdown:
	@FindBy(xpath = "//select[@name='zone_id']")
	WebElement stateDropdown;
	
	//Zipcode:
	@FindBy(name = "postcode")
	WebElement zipCode;
	
	//Login username:
	@FindBy(name = "loginname")
	WebElement loginName;
	
	//Login password:
	@FindBy(name = "password")
	WebElement passWord;
	
	//Confirm password:
	@FindBy(name = "password")
	WebElement confirmPassWord;
	
	//Agree to privacy policy:
	@FindBy(name = "agree")
	WebElement privacyPolicy;
	
	//Continue Button:
	@FindBy(xpath = "//button[@title='Continue']")
	WebElement continueButton;
	
	
	//Action Methods ------
	
	public void insertFirstName(String firstname) {
		firstName.sendKeys(firstname);
	}
	
	public void insertLastName(String lastname) {
		lastName.sendKeys(lastname);
	}
	
	public void insertEmail(String mail) {
		eMail.sendKeys(mail);
	}
	
	public void insertAddress1(String address1) {
		address_1.sendKeys(address1);
	}
	
	public void insertCity(String city) {
		cityField.sendKeys(city);
	}
	
	public void clickOnCountryId() {
		countryId.click();
	}
	
	public void selectCountry(String value) {
		countryId.click();
		Select countrySelect = new Select(countryDropdown);
		countrySelect.selectByValue(value);
	}
	
	public void selectState(String value) {
		stateId.click();
		Select stateSelect = new Select(stateDropdown);
		stateSelect.selectByValue(value);
	}
	
	public void insertPostCode(String zipcode) {
		zipCode.sendKeys(zipcode);
	}
	
	public void insertLoginName(String loginname) {
		loginName.sendKeys(loginname);
	}
	
	public void insertPassWord(String password) {
		passWord.sendKeys(password);
	}
	
	public void confirmPassWord(String password) {
		confirmPassWord.sendKeys(password);
	}
	
	public void clickOnPrivacyPolicy() {
		privacyPolicy.click();
	}
	
	public void clickOnContinueButton() {
		continueButton.click();
	}
		
}
