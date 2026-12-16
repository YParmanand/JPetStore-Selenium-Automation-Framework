package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class myAccountPage extends BasePage {
	
	public myAccountPage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath="//div[@id='WelcomeContent']")
	WebElement loginSmsVarification;
	
	@FindBy(xpath="//a[normalize-space()='Sign Out']")
	WebElement signOutLink;
	
	@FindBy(xpath="//area[@alt='Fish']")
	WebElement itemLink;
	
	
	
	public String getWelcomeVarificationF() {
		return loginSmsVarification.getText();
    }
	
	public boolean welcomeVarificationIsDisplayed() {
		try {
			
		 return loginSmsVarification.isDisplayed();
		}
		catch(Exception e){
			return false;
		}
    }
	
	public void ClickSignOutLink() {
		 signOutLink.click();
    }
	
	public void ClickitemLink() {
		itemLink.click();
   }
	

}
