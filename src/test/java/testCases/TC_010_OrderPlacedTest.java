package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddToCartPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.OrderConfirmationPage;
import pageObjects.OrderPlacedPage;
import pageObjects.PaymentDetailsPage;
import pageObjects.SelectCategoryPage;
import pageObjects.SelectProductPage;
import pageObjects.UpdateCart_ProceedToCheckoutPage;
import pageObjects.myAccountPage;
import testBase.BaseClass;

public class TC_010_OrderPlacedTest extends BaseClass {
	
	@Test
	public void varifyCategory() throws InterruptedException {
		
		
		//1.Go to where your sign in link is :
				HomePage hp=new HomePage(driver);
	   			hp.ClicklinkSign();
			  
				logger.info("*****HomePage clicked ********");
				
				//2. Login Page 
				 LoginPage lg=new LoginPage(driver);
				 
				 lg.setUserName(p.getProperty("Username"));   // "raj_001"
				 lg.setPassword(p.getProperty("password"));   //   "raj@123"
				 
				 //System.out.println(lg.setUserName("raj_001"));
				 Thread.sleep(2000);
				 lg.clickLogin();
				 
				 logger.info("*****LoginPage clicked ********");
				 
				 //3.Go to my Account page and varify you confiramtion sms
				 myAccountPage myacc=new myAccountPage(driver);
				 String acturalsms= myacc.getWelcomeVarificationF();
				 System.out.println(acturalsms);
				 //Assert.assertEquals(acturalsms, "Welcome !");  //"Welcome Raj!"

	
	           //4. Go to catagory page
				 
				 SelectCategoryPage selCate=new SelectCategoryPage(driver);
	            logger.info("*** Now we are selecting category from My accountPage ****");
	            
	            Thread.sleep(1000);
	            selCate.ClickfishCategoryLink();
	            
	            logger.info("*** Now we have selected Fish category from My accountPage ****");
	            
	          //5. Go to select productPage to seletct Specific Fish page
				 
	            SelectProductPage selAnyfish=new SelectProductPage(driver);
	            
	            logger.info("*** Now we are selecting FI-SW-01 Fish from Fish category from SelectProductPage ****");
	            
	            Thread.sleep(1000);
	            selAnyfish.ClicksepecificfishLink();
	            
	            logger.info("*** Now we Have selected FI-SW-01 Fish from Fish category from SelectProductPage ****");
	          
	           
	          //6. Go to select AddTocartPage to add one Specific Fish tocart
				 
	            AddToCartPage addtocard=new AddToCartPage(driver);
	            
	            logger.info("*** Now we are adding FI-SW-01 Fish to my cart from AddTocart Page ****");
	            
	            Thread.sleep(1000);
	            addtocard.ClicksepecificfishLink();
	            
	            logger.info("*** Now we have added FI-SW-01 Fish to my cart from AddTocart Page ****");
	      
	            
	            
	          //7. Go to Update and checkoutPage to updatecart and checkout the order
				 
	            UpdateCart_ProceedToCheckoutPage update_Proceed=new UpdateCart_ProceedToCheckoutPage(driver);
	            
	            logger.info("*** Now we are updating and checkoup page ****");
	            
	            Thread.sleep(1000);
	            update_Proceed.ClickupdatecartLink();
	            logger.info("*** Now cart Updated successfully  ****");

	            update_Proceed.ClickproceedLink();
	            
	            logger.info("*** Now we have Proceeded for Update and checkout Page ****");
	
	            
	          //8. Go to PaymentDatails Page to update payment details
				 
	            PaymentDetailsPage payment=new PaymentDetailsPage(driver);
	            
	            logger.info("*** Now we are filling payment details On payment page ****");
	            
	            Thread.sleep(1000);
	            payment.setCartType("MasterCard");
	            payment.setCartNo("8080 1234 7890");
	            payment.setexpDate("12/2028");
	            Thread.sleep(1000);
	            payment.clickOnContinueLink();
	            
	            logger.info("*** Now we have filled payment details payment Page ****");
	
	            
	          //9. Go to OrderConfirmation Page to confirm the order
				 
	            OrderConfirmationPage confi=new OrderConfirmationPage(driver);
	            
	            logger.info("*** Now we are on Order confirmaion page  ****");
	            
	             
	            Thread.sleep(1000);
	            confi.clickconfimLink();
	            
	            logger.info("*** Now we have confirmed order successfully ****");
	            
	            
	            //10. Go to OrderPlaced Page to see the order details
				 
	            OrderPlacedPage orderPlaced=new OrderPlacedPage(driver);
	            
	            logger.info("*** Now we are on last page  ****");
	            
	             
	            Thread.sleep(1000);
	            
	             String actualSMS=orderPlaced.getConfirmationSMS();
	             String ordno=orderPlaced.getOrderNoandDate();

	             System.out.println(actualSMS);
	             System.out.println("Your Ordered Details is :"+ordno);
	             Assert.assertEquals(actualSMS, "Thank you, your order has been submitted.");
	             orderPlaced.getOrderNoandDate();
		         logger.info("Your ordered Detail is :"+ordno);

	            logger.info("*** Thank you !!! order successfully placed !!! ****");
	
	}

}
