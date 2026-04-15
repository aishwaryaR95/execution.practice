package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	
	public static WebDriver initDriver(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver());
		}
		
	
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

      
        getDriver().manage().window().maximize();
		
		return getDriver();
		
	}

	public static WebDriver getDriver() {
		
		return driver.get();
	}
	
	public static void quitDriver() {
		getDriver().quit();
		driver.remove();
	}

}
