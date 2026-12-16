package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UpdateCart_ProceedToCheckoutPage extends BasePage {
	

	public UpdateCart_ProceedToCheckoutPage(WebDriver driver) {
		super(driver);
	}

	//Create object for myaccount page
	@FindBy(xpath="//input[@name='updateCartQuantities']")
	WebElement updatecart;
	
	@FindBy(xpath="//a[normalize-space()='Proceed to Checkout']")
	WebElement proceedlink;

	
	public void ClickupdatecartLink() {
		updatecart.click();
	}
		
		public void ClickproceedLink() {
			proceedlink.click();

	}

}
