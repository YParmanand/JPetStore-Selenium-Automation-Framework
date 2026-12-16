package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectCategoryPage extends BasePage{
	
	public SelectCategoryPage(WebDriver driver) {
		super(driver);
	}
//	
//	public SelectCategoryPage(WebDriver driver) {
//		// TODO Auto-generated constructor stub
//	}

	//Create object for myaccount page
	@FindBy(xpath="//area[@alt='Fish']")
	WebElement fishCategoryLink;

	
	public void ClickfishCategoryLink() {
		fishCategoryLink.click();
   }
}
