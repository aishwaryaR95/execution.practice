package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utils.DriverFactory;



public class BaseTest {
	
	@Parameters("browser")
	@BeforeMethod
	public void setup(String browser) {
		
		DriverFactory.initDriver(browser);
		DriverFactory.getDriver().get("https://demo.nopcommerce.com/");
		
	}
	
	@AfterMethod
	public void teardown() {
		DriverFactory.quitDriver();
	}
}
