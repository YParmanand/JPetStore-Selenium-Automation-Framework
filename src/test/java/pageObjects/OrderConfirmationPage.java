package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderConfirmationPage extends BasePage{
   
	
	public OrderConfirmationPage(WebDriver driver) {
		super(driver);
	}

	 
	@FindBy(xpath="//input[@value='Confirm']")
	WebElement confimLink;
	
	public void clickconfimLink() {
		confimLink.click();
	}
}
