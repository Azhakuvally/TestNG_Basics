package Packone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseClass {

	WebDriver driver ;
	
	
	
	@BeforeMethod
	
	public void launch () throws InterruptedException
	
	{
	               
		driver = new EdgeDriver() ;
		
		driver.manage().window().maximize();
		
		
		
		driver.get("https://www.amazon.in/");
		
		
		
		Thread.sleep(2000) ;
		
	}
	
	
	
	@AfterMethod
	
	public void quitbrowser ()
	
	{
		driver.quit();
	}
	

}
