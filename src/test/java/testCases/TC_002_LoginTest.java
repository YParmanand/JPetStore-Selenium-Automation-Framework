package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.myAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass{
	//public WebDriver driver;
	
	
	
	@Test(groups={"Sanity","Master"})
	public void verify_login() throws InterruptedException {
		
//		HomePage hp= new HomePage(driver);
//		  hp.ClicklinkSign();
//		  
		
		logger.info("****Start Execution of TC_002_LoginTest *****");
		
		
		//1.Go to where your sign in link is :
		HomePage hp=new HomePage(driver);
		hp.ClicklinkSign();
	  
		logger.info("*****HomePage clicked ********");
		
		//2. Login Page 
		 LoginPage lg=new LoginPage(driver);
		 
		 lg.setUserName(p.getProperty("Username"));   // "raj_001"
		 lg.setPassword(p.getProperty("password"));   //   "raj@123"
		 logger.info("*****Login detials filled ********");
		 //System.out.println(lg.setUserName("raj_001"));
		 Thread.sleep(1000);
		 lg.clickLogin();
		 
		 logger.info("*****LoginPage clicked ********");
		 
		 //3.Go to my Account page and varify you confiramtion sms
		 myAccountPage myacc=new myAccountPage(driver);
		 String acturalsms= myacc.getWelcomeVarificationF();
		 System.out.println(acturalsms);
		 Assert.assertEquals(acturalsms, "Welcome Ram!");  //"Welcome Raj!"
		 
		 logger.info("*****My Account Page Welcome SMS varifyed !*******");
	}

}
