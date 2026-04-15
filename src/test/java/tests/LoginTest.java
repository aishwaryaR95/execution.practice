package tests;

import org.testng.annotations.Test;


import base.BaseTest;
import pages.LoginPage;
import utils.DriverFactory;


public class LoginTest extends BaseTest{
	
	
//public static void main(String[] args) {
//	LoginTest lt = new LoginTest();
//	lt.validLogin();
//	}


@Test
public void validLogin() {
	
//	System.out.println(System.getProperty("java.class.path"));
	LoginPage lp = new LoginPage(DriverFactory.getDriver());
	lp.clickLink();
	lp.enterEmail("aishwarya.rajan22@gmail.com");
	lp.enterPassword("Test@123");
	lp.clickButton();
	
}

}
