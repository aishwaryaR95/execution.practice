package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
	}
	
	
	@FindBy(xpath = "//a[@href='/login?returnUrl=%2F']")
	WebElement loginLink;
	
	@FindBy(xpath = "//input[@class='email']")
	WebElement userEmail;
	
	@FindBy(xpath = "//input[@class='password']")
	WebElement userPassword;
	
	@FindBy(xpath = "//button[@class='button-1 login-button']")
	WebElement loginButton;
	
	
	public void enterEmail(String email) {
		userEmail.sendKeys(email);
	}
	
	public void enterPassword(String password) {
		userEmail.sendKeys(password);
	}
	
	public void clickButton() {
		loginButton.click();
	}
	
	public void clickLink() {
		loginLink.click();
	}
	
	

}
