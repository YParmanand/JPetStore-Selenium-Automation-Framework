package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectProductPage extends BasePage {

	
	public SelectProductPage(WebDriver driver) {
		super(driver);
	}

	//Create object for myaccount page
	@FindBy(xpath="//a[normalize-space()='FI-SW-01']")
	WebElement sepecificfishLink;

	
	public void ClicksepecificfishLink() {
		sepecificfishLink.click();
   }
}

