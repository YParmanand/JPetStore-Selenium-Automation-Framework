package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	  public static WebDriver driver;
	  
	  public Logger logger;
	  
	  public Properties p;
	  
//	//1. setupmathod for setting up the value
//		@BeforeClass(groups={"Sanity","Regression","Master"})
//		@Parameters({"os","browser"})
//		public void setup(String os,String br) throws IOException {
//			
//			//load the config.properties file here
//			
//			FileReader file= new FileReader("./src//test//resources//config.properties");
//			p= new Properties();
//			p.load(file);
//			
//			logger= LogManager.getLogger(this.getClass());
//			
//			switch(br.toLowerCase()) {
//			case "chrome":driver =new ChromeDriver();break;
//			case "edge": driver=new EdgeDriver();  break;
//			case "firefox": driver=new FirefoxDriver();break;
//			default:System.out.println("Invalid browser name...."); return;
//			
//			}
//			
//			
//			driver.manage().deleteAllCookies();
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//			
//			
//			//driver.get("https://petstore.octoperf.com/catalog");
//			
//			driver.get(p.getProperty("appUrl")); // loading url from properties file
//			
//			driver.manage().window().maximize();
//			     
//		}
	  
	  @BeforeClass(groups={"Sanity","Regression","Master"})
	  @Parameters({"os","browser"})
	  public void setup(String os, String br) throws IOException {

	      // Load config.properties
	      FileReader file = new FileReader("./src/test/resources/config.properties");

	      p = new Properties();
	      p.load(file);
	      file.close();

	      logger = LogManager.getLogger(this.getClass());

	      // Check operating system
	      System.out.println("Operating System: " + os);
	      System.out.println("Browser: " + br);

	      // Launch browser
	      switch (br.toLowerCase()) {

	          case "chrome":
	              driver = new ChromeDriver();
	              break;

	          case "edge":
	              driver = new EdgeDriver();
	              break;

	          case "firefox":
	              driver = new FirefoxDriver();
	              break;

	          default:
	              throw new IllegalArgumentException("Invalid browser: " + br);
	      }

	      driver.manage().deleteAllCookies();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	      driver.get(p.getProperty("appUrl"));

	      driver.manage().window().maximize();
	  }

		
		//2. tearDown method for close the window
		@AfterClass(groups={"Sanity","Regression","Master"})
		public void tearDonw() {
			driver.quit();
		}
		
		
		//@SuppressWarnings("deprecation")
		public String randomUserName() {
			String randowmUser=RandomStringUtils.randomAlphabetic(5);
			return randowmUser;
		}
		
		
		public String generatePassword() {
		    String pass=RandomStringUtils.randomAlphanumeric(6);
		    return pass;
		}
	
		
		//Function for taking screenshot;
		
		public String captureScreen(String tname) throws IOException {
			String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date(0));
			TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
			File sourceFile = takesScreenshot. getScreenshotAs(OutputType.FILE);
			String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname +"-"+timeStamp;
			File targetFile=new File(targetFilePath);
			sourceFile.renameTo(targetFile);
			return targetFilePath;
		}
	
}


