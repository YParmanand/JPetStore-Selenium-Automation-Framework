package testCases;

import java.time.Duration;

import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass{

	
	//3. verify method for main code of varification
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() throws InterruptedException {
		 
		
		logger.info("*** Starting of Testcase_001 ***");
		
		HomePage hp= new HomePage(driver);
		
		logger.info("***Clicked n Sign link***");
		 
		hp.ClicklinkSign();
		  
		logger.info("***Clicked on Register link***");
		 
		hp.ClickRegister();
		  
		  
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		  
		logger.info("***Intering the details in inputs box......***");  
		String uname=randomUserName();
		  regpage.setUserName(uname);
		  
		  String password=generatePassword();
		  regpage.setPassword(password);
		  regpage.setRepeatePassword(password);
		  
		  
		  regpage.setFirstName(uname);
		  regpage.setLastName("kumar");
		  
		  regpage.setEmail(uname+"@gmail.com");
		  regpage.setTelephone("1234567890");
		  
		  regpage.setAddress1("hyd");
		  regpage.setAddress2("bangalore");
		  regpage.setCity("Hi-tech");
		  regpage.setState("AP");
		  regpage.setZip("121212");
		  regpage.setCountry("India");
		  regpage.clickMylist();
		  regpage.clickMyBanner();
		  
		  logger.info("***Intered the details in inputs box......***");  
	      Thread.sleep(Duration.ofSeconds(1));
		  regpage.clickRegister();
		 
		  logger.info("*** Click on Register button ...........***"); 
		  System.out.println(uname+" User registerSuccessfully !");
		  System.out.println("User Password is :"+password);
		  
		  String welcomeconfimSms=regpage.getWelcomeConfirmationMsg();
		  System.out.println(welcomeconfimSms);
		  
		  
		  System.out.println("clicked button triggred !");
		  
		//  Assert.assertEquals(welcomeconfimSms,"Welcome"+uname);

	}
	
	
}
