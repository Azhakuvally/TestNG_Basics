package Packone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FlexibilitytoselectBrowswer {
	
	WebDriver driver ;
	@Parameters("browser")
	@Test
	
	
	
	public void launchBrowser(String browsername)
	
	{
		if(browsername.equalsIgnoreCase("Chrome"))
			
		{
			
			driver = new ChromeDriver();
			driver.get("https://www.amazon.in/");
			
		}
		
		
if(browsername.equalsIgnoreCase("Mozilla"))
			
		{
			
			driver = new FirefoxDriver();
			driver.get("https://www.flipkart.com/");
			
		}


if(browsername.equalsIgnoreCase("Edge"))
	
{
	
	driver = new EdgeDriver();
	driver.get("https://www.facebook.com/");
	
}


		
	}

}
