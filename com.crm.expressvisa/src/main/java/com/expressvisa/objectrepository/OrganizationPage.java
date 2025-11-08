package com.expressvisa.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OrganizationPage {

	
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusIcon;
	
	@FindBy(name="accountname")
	private WebElement accnText;
	
	@FindBy(name="website")
	private WebElement websitetextfield;
	
	@FindBy(name="@FindBy(name=")
	private WebElement Tickerstextfield;
	
	@FindBy(name="account_name")
	private WebElement Memberfield;
	
	@FindBy (id="employees")
	private WebElement EmpText;
	
	@FindBy(id="email2")
	private WebElement emaiTextfield;
	
@FindBy (name="industry")
private WebElement industryDropDown;
    
    
    
	@FindBy (name="accounttype")
	private WebElement typedwn;
	
	
	
	@FindBy (name="emailoptout")
	private WebElement emailcheckbox;
	
	@FindBy (name="assigntype")
	private WebElement AssignTo;
	
	@FindBy(id="phone")
	private WebElement contanct;
	
	@FindBy(id="fax")
	private WebElement faxtext;
	
	@FindBy (id="otherphone")
	private WebElement Phone;
	
	@FindBy (id="email1")
	private WebElement email1text;
	
	@FindBy (id="ownership")
	private WebElement ownertext;
	
	@FindBy (name="ownership")
	private WebElement nonedropdown;
	
	
	@FindBy (name="bill_street")
	private WebElement billingtxt;
	
	@FindBy (name="ship_street")
	private WebElement shippingtxt;
	
	@FindBy(name="button")
	private WebElement savebtn;
	
	@FindBy(xpath="//input[@title='Cancel [Alt+X]']")
	private WebElement cancelbtn;
	
	
	
	
	@FindBy (id="siccode")
	private WebElement sicCode;
	
	@FindBy (name="annual_revenue")
	private WebElement annualrevenue;
	
	@FindBy (name="notify_owner")
	private WebElement Notification;
	

	public OrganizationPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	

	

	public WebElement getAccnText() {
		return accnText;
	}




	public WebElement getWebsitetextfield() {
		return websitetextfield;
	}




	public WebElement getTickerstextfield() {
		return Tickerstextfield;
	}




	public WebElement getMemberfield() {
		return Memberfield;
	}




	public WebElement getEmpText() {
		return EmpText;
	}




	public WebElement getEmaiTextfield() {
		return emaiTextfield;
	}




	public WebElement getIndustryDropDown() {
		return industryDropDown;
	}




	public WebElement getTypedwn() {
		return typedwn;
	}




	public WebElement getEmailcheckbox() {
		return emailcheckbox;
	}




	public WebElement getAssignTo() {
		return AssignTo;
	}




	public WebElement getPlusIcon() {
		return plusIcon;
	}




	public WebElement getContanct() {
		return contanct;
	}




	public WebElement getFaxtext() {
		return faxtext;
	}




	public WebElement getPhone() {
		return Phone;
	}




	public WebElement getEmail1text() {
		return email1text;
	}




	public WebElement getOwnertext() {
		return ownertext;
	}




	public WebElement getNonedropdown() {
		return nonedropdown;
	}




	public WebElement getSicCode() {
		return sicCode;
	}




	public WebElement getAnnualrevenue() {
		return annualrevenue;
	}




	public WebElement getNotification() {
		return Notification;
	}




	public WebElement getBillingtxt() {
		return billingtxt;
	}




	public WebElement getShippingtxt() {
		return shippingtxt;
	}




	public WebElement getSavebtn() {
		return savebtn;
	}




	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	public void createorg(WebDriver driver,String name,String phone,String billing,String shipping) {
		OrganizationPage op=new OrganizationPage( driver);
		op.getAccnText().sendKeys(name);
		op.getContanct().sendKeys(phone);
		WebElement address = op.getIndustryDropDown();
		Select s=new Select(address);
		s.selectByContainsVisibleText("Engineering");
		op.getBillingtxt().sendKeys(billing);
		op.getShippingtxt().sendKeys(shipping);
	}
	
}
