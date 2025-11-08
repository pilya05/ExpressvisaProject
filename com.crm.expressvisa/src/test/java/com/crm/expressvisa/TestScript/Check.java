package com.crm.expressvisa.TestScript;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.expressvisa.Genericlybrary.BaseClass;
import com.crm.expressvisa.Genericlybrary.ListenerImplimentation;
import com.expressvisa.objectrepository.HomePage;
import com.expressvisa.objectrepository.OrganizationPage;
@Listeners(ListenerImplimentation.class)
public class Check extends BaseClass {


@Test
public void test() throws IOException {
	HomePage hp=new HomePage(driver);
	hp.getOrganizationlink().click();
	OrganizationPage op=new OrganizationPage(driver);
	op.getPlusIcon().click();
	op.createorg(driver, "Qspider", "9325523775", "Mumbai", "Banglore");
	/*FileUtility f=new FileUtility();
	f.readDatafromProperty("exData");*/
	
}
}
