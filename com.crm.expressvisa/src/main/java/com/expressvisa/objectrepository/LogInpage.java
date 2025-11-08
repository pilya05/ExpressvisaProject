package com.expressvisa.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogInpage {

	//declaration
	@FindBy(name = "user_name") private WebElement untbx;
	
	@FindBy(name = "user_password") private WebElement pwtbx;
	
	@FindBy(id = "submitButton")  private WebElement lgbtn;
	
	//initialization
	public LogInpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtbx() {
		return pwtbx;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}
	public void Login(WebDriver driver,String username,String password) {
		LogInpage lp=new LogInpage(driver);
		lp.getUntbx().sendKeys(username);
		lp.getPwtbx().sendKeys(password);
		lp.getLgbtn().click();
	}
}
