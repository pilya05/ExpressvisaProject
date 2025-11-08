package com.crm.expressvisa.Genericlybrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {

	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void ImplicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); 
	}
	public void navigatToApplication(WebDriver driver,String url) {
		driver.get(url);
	}
	public void Mouseover(WebDriver driver,WebElement address) {
		Actions a=new Actions(driver);
		a.moveToElement(address).perform();
	}
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	 public void dropdown(WebElement address,String Dropname) {
	    	Select s=new Select(address);
	    	s.selectByContainsVisibleText(Dropname);
	
	 }
}
