package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage extends BasePage {

	
	public AddToCartPage(WebDriver driver) {
		super(driver);
	}

	//Create object for myaccount page
	@FindBy(xpath="//tbody/tr[2]/td[5]/a[1]")
	WebElement addOnefishTocartLink;

	
	public void ClicksepecificfishLink() {
		addOnefishTocartLink.click();
}
}