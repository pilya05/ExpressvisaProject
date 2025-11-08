package com.expressvisa.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class dropD {

	public WebDriver driver;
	


	@FindBy (name="industry") private WebElement industryDropDown;
    
    public void dropdown(String O) {
    	Select s=new Select(industryDropDown);
    	s.selectByIndex(5);
    	
    }
}