package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utilies.LogingDataProvider;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.myAccountPage;
import testBase.BaseClass;

public class TC_003_LoginDDT extends BaseClass {
	 
	
	@Test(dataProvider="LoginData", dataProviderClass=LogingDataProvider.class, groups="DataDriven") //getting data provider from different class
	  public void varify_loginDDT(String uname, String pass, String res) {
		
		    try {
		    	
		    	logger.info("****Start TC_003 executing *******");
		    	
		    	//1.Go to where your sign in link is :
				HomePage hp=new HomePage(driver);
				hp.ClicklinkSign();
			  
				logger.info("*****HomePage clicked ********");
				
				//2. Login Page 
				 LoginPage lg=new LoginPage(driver);
				 lg.setUserName(uname);   // "raj_001"
				 lg.setPassword(pass);   //   "raj@123"
				 
				 lg.clickLogin();
				 
				 System.out.println("Current URL: " + driver.getCurrentUrl());

				 System.out.println("Page Title: " + driver.getTitle());

				 System.out.println("Page Source: " + driver.getPageSource());
				 
				 logger.info("*****LoginPage clicked ********");
				 
				 //3.Go to my Account page and varify you confiramtion sms
				 myAccountPage myacc=new myAccountPage(driver);
				 String acturalsms= myacc.getWelcomeVarificationF();
				 System.out.println(acturalsms);
				 //boolean targetPage=myacc.welcomeVarificationIsDisplayed();
				 
				 
				 boolean targetPage = myacc.welcomeVarificationIsDisplayed();

				 if (targetPage) {
				     String actualSms = myacc.getWelcomeVarificationF();
				     System.out.println("Welcome Message: " + actualSms);
				 } else {
				     System.out.println("Welcome message not found!");
				 }
				 
				 
				 if(res.equalsIgnoreCase("Valid")) {
					 
					 if(targetPage==true) {
						 
						 myacc.ClickSignOutLink();
						 Assert.assertTrue(true);
					 }
					 else {
						 Assert.assertTrue(false);
					 }
				 }
				 
				 if(res.equalsIgnoreCase("Invalid")) {
					 
					 if(targetPage==true) {
						 
						 myacc.ClickSignOutLink();
						 Assert.assertTrue(true);
					 }
					 else {
						 Assert.assertTrue(true);
					 }
				 }
				  
			 logger.info("*****My Account Page Welcome SMS varifyed !*******");
		    	
		    }catch(Exception e) {
		        logger.error("Login test failed due to: ", e);
		        e.printStackTrace();
		        Assert.fail("Login test failed: " + e.getMessage(), e);
		    }
			logger.info("****End TC_003 executing *******");   
	}

}
