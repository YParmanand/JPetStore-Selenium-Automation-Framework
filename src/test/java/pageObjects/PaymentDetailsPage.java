package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class PaymentDetailsPage extends BasePage {
	
	public PaymentDetailsPage(WebDriver driver) {
		super(driver);
	}

	 
	@FindBy(xpath="//select[@name='cardType']")
	WebElement cartType;
	
	@FindBy(xpath="//input[@name='creditCard']")
	WebElement cardno;

	
	@FindBy(xpath="//input[@name='expiryDate']")
	WebElement expDate;
	
	@FindBy(xpath="//input[@name='newOrder']")
	WebElement continueLink;
	
	public void setCartNo( String cno) {
		cardno.sendKeys(cno);
	}
	
	public void setexpDate( String expD) {
		expDate.clear();
		expDate.sendKeys(expD);
	}
	
	public void setCartType( String carttype) {
		Select cart = new Select(cartType);
		expDate.clear();
		cart.selectByVisibleText(carttype);
	}
	
	public void clickOnContinueLink() {
		continueLink.click();
	}

}
