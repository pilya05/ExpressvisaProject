package com.expressvisa.objectrepository;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement logouticon;
	
	@FindBy(linkText = "Calendar")
	private WebElement Calenderlink;
	
	@FindBy(linkText = "Leads")
	private WebElement Leadslink;
	
	@FindBy(linkText = "Organizations")
	private WebElement Organizationlink;
	
	@FindBy(linkText = "Contacts")
	private WebElement Contactslink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement Opportunitieslink;
	
	@FindBy(linkText = "Products")
	private WebElement Productslink;
	
	@FindBy(linkText = "Documents")
	private WebElement Documentslink;
	
	@FindBy(linkText = "Email")
	private WebElement Emaillink;
	
	@FindBy(linkText = "Trouble Tickets")
	private WebElement TroubleTicketslink;
	
	@FindBy(linkText = "Dashboard")
	private WebElement Dashboardlink;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutbutton;
	 
	public HomePage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLogouticon() {
		return logouticon;
	}

	public WebElement getSignoutbutton() {
		return signoutbutton;
	}

	public WebElement getCalenderlink() {
		return Calenderlink;
	}

	public WebElement getLeadslink() {
		return Leadslink;
	}

	public WebElement getOrganizationlink() {
		return Organizationlink;
	}

	public WebElement getContactslink() {
		return Contactslink;
	}

	public WebElement getOpportunitieslink() {
		return Opportunitieslink;
	}

	public WebElement getProductslink() {
		return Productslink;
	}

	public WebElement getDocumentslink() {
		return Documentslink;
	}

	public WebElement getEmaillink() {
		return Emaillink;
	}

	public WebElement getTroubleTicketslink() {
		return TroubleTicketslink;
	}

	public WebElement getDashboardlink() {
		return Dashboardlink;
	}
	
	
}


