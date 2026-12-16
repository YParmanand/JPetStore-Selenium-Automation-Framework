package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage {
	
	   public AccountRegistrationPage(WebDriver driver) { //constructor for AccountRegistrationPage  
		   super(driver);
	   }
	   
	   
	   
	   @FindBy(xpath="//input[@name='username']")
		 WebElement txtUsername;
	   
	   
	   @FindBy(xpath="//input[@name='password']")
		 WebElement txtPassword;
	   
	   @FindBy(xpath="//input[@name='repeatedPassword']")
		 WebElement txtRepeatedPassword;
		    
	   
	   
	 @FindBy(xpath="//input[@name='firstName']")
	 WebElement txtFirstName;
	 
	 @FindBy(xpath="//input[@name='lastName']")
	 WebElement txtLastName;
	 
	 @FindBy(xpath="//input[@name='email']")
	 WebElement txtEmail;
	 
	 @FindBy(xpath="//input[@name='phone']")
	 WebElement txtTelephone;
	 
	 @FindBy(xpath="//input[@name='address1']")
	 WebElement txtAddress1;
	 
	 @FindBy(xpath="//input[@name='address2']")
	 WebElement txtAddress2;
	 
	 
	 @FindBy(xpath="//input[@name='city']")
	 WebElement txtCity;
	 
	 @FindBy(xpath="//input[@name='state']")
	 WebElement txtState;
	 
	 @FindBy(xpath="//input[@name='zip']")
	 WebElement txtZip;
	 
	 @FindBy(xpath="//input[@name='country']")
	 WebElement txtCountry;
	 
	 @FindBy(xpath="//input[@name='listOption']")
	 WebElement checkMylist;
	 
	 
	 @FindBy(xpath="//input[@name='bannerOption']")
	 WebElement chechMyBanner;
	  
	
	 
	 @FindBy(xpath="//input[@name='newAccount']")
	 WebElement clickNewAccount;
	 
	
	 @FindBy(xpath="//div[@id='WelcomeContent']")
	 WebElement welcomeMsgConfirmation;
	 
	 //Now create the methods for setting the values for according to their captured xpaths;
	 
	 public void setUserName(String username) {
		 txtUsername.sendKeys(username);
	 }
	 
	 public void setPassword(String pass) {
		 txtPassword.sendKeys(pass);
	 }
	 

	 public void setRepeatePassword(String repeatepass) {
		 txtRepeatedPassword.sendKeys(repeatepass);
	 }
	 
	 
	 
	 public void setFirstName(String fname) {
		 txtFirstName.sendKeys(fname);
	 }
	 
	 public void setLastName(String lname) {
		 txtLastName.sendKeys(lname);
	 }
	 
	 public void setEmail(String emain) {
		 txtEmail.sendKeys(emain);
	 }
	 
	 public void setTelephone(String tel) {
		 txtTelephone.sendKeys(tel);
	 }
	 
	 public void setAddress1(String add1) {
		 txtAddress1.sendKeys(add1);
	 }
	 
	 public void setAddress2(String add2) {
		 txtAddress2.sendKeys(add2);
	 }
	 
	 public void setCity(String city) {
		 txtCity.sendKeys(city);
	 }
	 
	 public void setState(String state) {
		 txtState.sendKeys(state);
	 }
	 
	 public void setZip(String zip) {
		 txtZip.sendKeys(zip);
	 }
	 
	 public void setCountry(String country) {
		 txtCountry.sendKeys(country);
	 }
	 
	 
	 
	 public void clickMylist() {
		 checkMylist.click();
	 }
	 

	 
	 public void clickMyBanner() {
		 chechMyBanner.click();
	 }
	 
	 public void clickRegister() {
		 clickNewAccount.click();
	 }
	 
	 
	 public String getWelcomeConfirmationMsg() {
		  try {
			  System.out.println("Welcome sms triggerd");
			  System.out.println(welcomeMsgConfirmation.getText());
			  return (welcomeMsgConfirmation.getText());
		  }
		  catch(Exception e){
			  return e.getMessage();
		  }
	 }
	 
	 
	   
	 }