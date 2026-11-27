package com.DemoWebShop.objectrepoistory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
		//this refers current obj
	}
	@FindBy(linkText ="Register")
	private WebElement registerlink;
	@FindBy(id="gender-female")
	private WebElement femaleradiobtn;
	@FindBy(id="FirstName")
	private WebElement FNfield;
	@FindBy(id="LastName")
	private WebElement LNfield;
	@FindBy(id="Email")
	private WebElement emailfield;
	@FindBy(id="Password")
	private WebElement pwdfield;
	@FindBy(id="ConfirmPassword")
	private WebElement confirmpwd;
	@FindBy(id="register-button")
	private WebElement registerbtn;
	@FindBy(linkText="Log out")
	private WebElement logoutlink;
	public WebElement getRegisterlink() {
		return registerlink;
	}
	public WebElement getFemaleradiobtn() {
		return femaleradiobtn;
	}
	public WebElement getFNfield() {
		return FNfield;
	}
	public WebElement getLNfield() {
		return LNfield;
	}
	public WebElement getEmailfield() {
		return emailfield;
	}
	public WebElement getPwdfield() {
		return pwdfield;
	}
	public WebElement getConfirmpwd() {
		return confirmpwd;
	}
	public WebElement getRegisterbtn() {
		return registerbtn;
	}
	public WebElement getLogoutlink() {
		return logoutlink;
	}
	
	
	
}
