package com.crm.expressvisa.Genericlybrary;

import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;
import com.expressvisa.objectrepository.HomePage;
import com.expressvisa.objectrepository.LogInpage;

public class BaseClass {
	
	public WebDriver driver;
	FileUtility f=new FileUtility();
	SeleniumUtility sutil=new SeleniumUtility();
	@Test
	@BeforeSuite
	public void databaseconnected() {
		Reporter.log("Database connected",true);
	}
	//@Parameters("browser")
	@BeforeTest
	public void launchBrowser(@Optional("chrome")String Browser) throws IOException {
		if(Browser.equals("chrome")) {
		driver=new ChromeDriver();
		}
		else if(Browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(Browser.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		sutil.maximize(driver);
		sutil.ImplicitlyWait(driver);
		FileUtility f=new FileUtility();
		String URL = f.readDatafromProperty("url");
		sutil.navigatToApplication(driver, URL);
		Reporter.log("Browser Launched Succesflly",true);
		
	}
	@BeforeMethod
	public void logIn() throws IOException {
		String USN = f.readDatafromProperty("username");
		String pwd= f.readDatafromProperty("password");
		LogInpage lp=new LogInpage(driver);
		lp.Login(driver, USN, pwd);
		Reporter.log("Login successfully",true);
	}
	
	@AfterMethod
	public void logOut() {
		HomePage hp=new HomePage(driver);
		WebElement element = hp.getLogouticon();
		sutil.Mouseover(driver, element);
		hp.getSignoutbutton().click();
		Reporter.log("Successfully logedOut",true);
	}
	@AfterTest
	public void browserClosed() {
		sutil.closeBrowser(driver);
		Reporter.log("Browser closed",true);
	}
	@AfterSuite
	public void dataBaseDisconnected() {
		Reporter.log("Database Disconnected",true);
	}
 
}
