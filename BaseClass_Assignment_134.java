package Packone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;



public class BaseClass_Assignment_134 {
	
	
	WebDriver driver ;
	
	@Parameters("browsername") 
	
	@BeforeMethod
	
	public void LaunchBrowser (String Browser)
	
	{
		
		if(Browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver () ;
		}
		
		if(Browser.equalsIgnoreCase("Mozilla"))
		{
			driver = new FirefoxDriver () ;
		}
		
		
		if(Browser.equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver () ;
		}
		
		
		
		
		
	}
	
	
	
	
	@AfterMethod
	
	
	public void closebrowser()
	
	{
		driver.quit(); 
		
	}

}
