package Packone;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SelectAutoSuggestionAmazon extends BaseClass
{
	
	
	@Test
	
	public void autosuggestion() throws InterruptedException
	
	{
		
		driver = new ChromeDriver() ;
		driver.manage().window().maximize();
driver.get("https://www.amazon.in/");
		
		driver.navigate().refresh() ;
		
		Thread.sleep(2000) ;
		
		
		
 WebElement e1 = driver.findElement(By.xpath("//input[@role='searchbox']")) ;
		 
		 e1.sendKeys("Kurta") ;
		 
		 
		 
		Thread.sleep(2000);
		
		 List<WebElement> list = driver.findElements(By.xpath("//div[@class='left-pane-results-container']/child::div")) ;
		 
		 
		 WebElement e2 = list.get(3) ;
		
		 
		e2.click() ;
	}

}
 