package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
    
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
@FindBy(xpath="//a[normalize-space()='Sign In']")
WebElement linkSign;

//a[normalize-space()='Sign In']
	
@FindBy(xpath="//a[normalize-space()='Register Now!']")
WebElement linkRegister;
		
	public void ClicklinkSign() {
		linkSign.click();
	}
		

	public void ClickRegister() {
         linkRegister.click();
	}
}
