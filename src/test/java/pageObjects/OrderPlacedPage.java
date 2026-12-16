package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderPlacedPage extends BasePage {

	
	public OrderPlacedPage(WebDriver driver) {
		super(driver);
	}

	 
	@FindBy(xpath="//li[normalize-space()='Thank you, your order has been submitted.']")
	WebElement orderPlacedSMS;
	
	
	@FindBy(xpath="//th[@align='center']")
	WebElement orderDetails;
	
	
	public String getConfirmationSMS() {
		   return orderPlacedSMS.getText();
	}
	
	public String getOrderNoandDate() {
		   return orderDetails.getText();
	}
	
	
}
