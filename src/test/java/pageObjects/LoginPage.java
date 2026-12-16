package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	
	
//	@FindBy(xpath="//a[normalize-space()='Sign In']")
//	WebElement linkSign;
//	
//	public void ClicklinkSign() {
//		linkSign.click();
//	}
	
	//input[@name='username']
	
	@FindBy(xpath="//input[@name='username']")
	WebElement txtUsername;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtPass;
	
	@FindBy(xpath="//input[@name='signon']")
	WebElement linkLogin;
	
	//input[@name='signon']
	
//	@FindBy(xpath="//div[@id='WelcomeContent']")
//	WebElement loginSmsVarification;
	
	
	public void setUserName(String uname) {
		txtUsername.clear();
		txtUsername.sendKeys(uname);
		
	}
	

	public void setPassword(String pass) {
		txtPass.clear();
		txtPass.sendKeys(pass);
		
	}
	
	public void clickLogin() {
		linkLogin.click();
	}
	
//	public String getWelcomeVarificationF() {
//		return loginSmsVarification.getText();
//	}

}
